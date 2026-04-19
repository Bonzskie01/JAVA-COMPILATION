import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MonthlysalePanel extends JPanel {
    private DefaultTableModel tableModel;
    private JTextField searchBar;
    private JTable monthlySalesReportTable;

    public MonthlysalePanel() {
        setLayout(new BorderLayout());

        JPanel rightSidePanel = new JPanel(new BorderLayout());
        rightSidePanel.setVisible(true);

        // Center Panel for Table
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 20, 25));

        String[] columnNames = {"Month", "Monthly Sales (₱)"};
        tableModel = new DefaultTableModel(columnNames, 0);
        monthlySalesReportTable = new JTable(tableModel);

        // Table Header Styling
        JTableHeader header = monthlySalesReportTable.getTableHeader();
        header.setBackground(new Color(85, 42, 0)); // Brown color
        header.setForeground(Color.WHITE);          // Text color
        header.setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane tableScrollPane = new JScrollPane(monthlySalesReportTable);
        centerPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Delete and Update Buttons Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 100));
        JButton deleteButton = new JButton("Delete");
        JButton updateButton = new JButton("Update");

        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        searchBar = new JTextField();
        searchBar.setPreferredSize(new Dimension(300, 25));
        JButton searchButton = new JButton("Search");

        searchPanel.add(searchBar);
        searchPanel.add(searchButton);

        rightSidePanel.add(centerPanel, BorderLayout.CENTER);
        rightSidePanel.add(searchPanel, BorderLayout.NORTH);

        add(rightSidePanel);

        // Load data from the text file
        loadMonthlySalesDataFromFile();

        // Button actions (can be expanded with functionality)
        updateButton.addActionListener(e -> updateSelectedRow());
        deleteButton.addActionListener(e -> deleteSelectedRow());
        searchButton.addActionListener(e -> searchByMonth());
    }

    // Load monthly sales data from a text file
    private void loadMonthlySalesDataFromFile() {
        Map<Integer, Double> monthlySales = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("daily_sales.txt"))) {
            String line;
            double currentSubtotal = 0;
            String currentDate = null;

            while ((line = br.readLine()) != null) {
                // Check if the line contains a date (start of a new order)
                if (line.startsWith("202")) {
                    // If there is a previous subtotal, add it to the month
                    if (currentDate != null && currentSubtotal > 0) {
                        int month = Integer.parseInt(currentDate.split("-")[1]);
                        monthlySales.put(month, monthlySales.getOrDefault(month, 0.0) + currentSubtotal);
                    }

                    // Extract date (YYYY-MM-DD)
                    currentDate = line.trim();

                    // Reset subtotal for the new order
                    currentSubtotal = 0;
                }

                // Check for "Subtotal:" line and extract the amount
                if (line.startsWith("Subtotal:")) {
                    String[] parts = line.split(":");
                    if (parts.length > 1) {
                        try {
                            String subtotal = parts[1].trim();
                            currentSubtotal = Double.parseDouble(subtotal.replace("₱", "").trim());
                        } catch (NumberFormatException e) {
                            continue; // Skip invalid subtotal lines
                        }
                    }
                }
            }

            // Add the last order's subtotal to the correct month
            if (currentDate != null && currentSubtotal > 0) {
                int month = Integer.parseInt(currentDate.split("-")[1]);
                monthlySales.put(month, monthlySales.getOrDefault(month, 0.0) + currentSubtotal);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading the file: " + e.getMessage());
        }

        // Clear existing data and add data to the table
        tableModel.setRowCount(0);

        for (Map.Entry<Integer, Double> entry : monthlySales.entrySet()) {
            tableModel.addRow(new Object[]{getMonthName(entry.getKey()), "₱" + String.format("%.2f", entry.getValue())});
        }
    }

    // Convert month number to month name
    private String getMonthName(int monthNumber) {
        String[] monthNames = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        return monthNumber >= 1 && monthNumber <= 12 ? monthNames[monthNumber - 1] : "Unknown";
    }
    // Update the selected row and corresponding data in the text file
private void updateSelectedRow() {
    int selectedRow = monthlySalesReportTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to update.");
        return;
    }

    // Get the selected month and current sales amount
    String monthName = tableModel.getValueAt(selectedRow, 0).toString();
    String currentSales = tableModel.getValueAt(selectedRow, 1).toString().replace("₱", "").trim();

    // Prompt the user for a new sales amount
    String newSalesInput = JOptionPane.showInputDialog(this, "Enter new sales amount for " + monthName + ":", currentSales);
    if (newSalesInput == null || newSalesInput.trim().isEmpty()) {
        return; // User cancelled or entered empty input
    }

    try {
        double newSalesAmount = Double.parseDouble(newSalesInput.trim());

        // Update the table model
        tableModel.setValueAt("₱" + String.format("%.2f", newSalesAmount), selectedRow, 1);

        // Get the month index (1-12) from the month name
        int monthIndex = getMonthIndex(monthName);

        // Update the file content
        updateFileForMonth(monthIndex, newSalesAmount);

        JOptionPane.showMessageDialog(this, "Sales data updated successfully.");

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid sales amount. Please enter a valid number.");
    }
}

// Helper method to update the file for the selected month
private void updateFileForMonth(int monthIndex, double newSalesAmount) {
    try (BufferedReader br = new BufferedReader(new FileReader("daily_sales.txt"))) {
        StringBuilder newContent = new StringBuilder();
        String line;
        boolean inOrderForMonth = false;
        double currentSubtotal = 0;

        while ((line = br.readLine()) != null) {
            if (line.startsWith("202")) {
                String date = line.trim();
                int fileMonth = Integer.parseInt(date.split("-")[1]);
                inOrderForMonth = (fileMonth == monthIndex);
                newContent.append(line).append("\n");
                continue;
            }

            if (inOrderForMonth && line.startsWith("Subtotal:")) {
                // Replace the subtotal with the new sales amount
                line = "Subtotal: ₱" + String.format("%.2f", newSalesAmount);
                inOrderForMonth = false; // Reset the flag after updating subtotal
            }

            newContent.append(line).append("\n");
        }

        // Write the updated content back to the file
        java.nio.file.Files.write(java.nio.file.Paths.get("daily_sales.txt"), newContent.toString().getBytes());

    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error updating the file: " + e.getMessage());
    }
}

    // Delete the selected row
// Delete the selected row and corresponding data from the text file
    private void deleteSelectedRow() {
        int selectedRow = monthlySalesReportTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }

        // Get the month from the selected row
        String monthName = tableModel.getValueAt(selectedRow, 0).toString();
        int monthIndex = getMonthIndex(monthName);

        if (monthIndex == -1) {
            JOptionPane.showMessageDialog(this, "Invalid month selected.");
            return;
        }

        // Read the file and filter out entries for the selected month
        try (BufferedReader br = new BufferedReader(new FileReader("daily_sales.txt"))) {
            StringBuilder newContent = new StringBuilder();
            String line;
            boolean skipOrder = false;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("202")) {
                    String date = line.trim();
                    int fileMonth = Integer.parseInt(date.split("-")[1]);
                    skipOrder = (fileMonth == monthIndex);
                }

                if (!skipOrder) {
                    newContent.append(line).append("\n");
                }
            }

            // Write the filtered content back to the file
            java.nio.file.Files.write(java.nio.file.Paths.get("daily_sales.txt"), newContent.toString().getBytes());
            
            // Remove the row from the table
            tableModel.removeRow(selectedRow);
            JOptionPane.showMessageDialog(this, "Data for the selected month has been deleted successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error updating the file: " + e.getMessage());
        }
    }

// Helper method to get the month index (1-12) from month name
    private int getMonthIndex(String monthName) {
        String[] monthNames = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };

        for (int i = 0; i < monthNames.length; i++) {
            if (monthNames[i].equalsIgnoreCase(monthName)) {
                return i + 1;
            }
        }
        return -1; // Invalid month name
    }


    // Search by month name
    private void searchByMonth() {
        String searchQuery = searchBar.getText().trim().toLowerCase();
        if (searchQuery.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a month to search.");
            return;
        }

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String month = tableModel.getValueAt(i, 0).toString().toLowerCase();
            if (month.contains(searchQuery)) {
                monthlySalesReportTable.setRowSelectionInterval(i, i);
                monthlySalesReportTable.scrollRectToVisible(monthlySalesReportTable.getCellRect(i, 0, true));
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "No records found for the entered month.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Monthly Sales Panel");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.add(new MonthlysalePanel());
        frame.setVisible(true);
    }
}
