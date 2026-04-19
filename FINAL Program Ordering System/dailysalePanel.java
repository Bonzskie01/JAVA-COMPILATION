import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.table.*;
import java.util.Vector;
import java.util.LinkedHashMap;
import java.util.Map;

public class dailysalePanel extends JPanel {
    private DefaultTableModel tableModel_dailysales;
    private JTable DailySalesReportTable;
    private JTextField SearchBar_dailysales;
    private Vector<Vector<Object>> originalData; // To store original data for resetting the table

    public dailysalePanel() {
        setLayout(new BorderLayout());
        JPanel RightSidePanel_2 = new JPanel(new BorderLayout());
        RightSidePanel_2.setVisible(true);

        // Title Panel
        JPanel titlePanel = new JPanel();
        ImageIcon image = new ImageIcon("logo.png");
        Image img = image.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        ImageIcon scaledImageIcon = new ImageIcon(img);

        JLabel imageLabel = new JLabel(scaledImageIcon);
        JLabel Title = new JLabel("DAILY SALES");
        Title.setFont(new Font("Arial", Font.BOLD, 50));
        Title.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        titlePanel.add(imageLabel, BorderLayout.WEST);
        titlePanel.add(Title);

        // Center Panel for Table
        JPanel centerPanel_dailysales = new JPanel(new BorderLayout());
        centerPanel_dailysales.setBorder(BorderFactory.createEmptyBorder(0, 25, 20, 25));

        // Table Setup
        String[] ColumnNames = {"Date", "Product Name", "Total Price"};
        tableModel_dailysales = new DefaultTableModel(ColumnNames, 0);
        DailySalesReportTable = new JTable(tableModel_dailysales);

        JTableHeader header_dailysales = DailySalesReportTable.getTableHeader();
        header_dailysales.setBackground(new Color(85, 42, 0));
        header_dailysales.setForeground(Color.WHITE);
        header_dailysales.setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane tableScrollPane_dailysales = new JScrollPane(DailySalesReportTable);
        centerPanel_dailysales.add(tableScrollPane_dailysales, BorderLayout.CENTER);

        // Delete and Update Buttons Panel
        JPanel DeleteAndUpdateButtonPanel_dailysales = new JPanel(new GridLayout(1, 2, 10, 100));
        JButton DeleteButton_dailysales = new JButton("Delete");
        DeleteAndUpdateButtonPanel_dailysales.add(DeleteButton_dailysales);
        centerPanel_dailysales.add(DeleteAndUpdateButtonPanel_dailysales, BorderLayout.SOUTH);

        // Search Panel
        JPanel SearchButtonAndSearchBarPanel_dailysales = new JPanel(new FlowLayout(FlowLayout.CENTER));
        SearchButtonAndSearchBarPanel_dailysales.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        SearchBar_dailysales = new JTextField(40);
        JButton SearchButton_dailysales = new JButton("Search");
        JButton ResetButton_dailysales = new JButton("Reset");

        SearchButtonAndSearchBarPanel_dailysales.add(SearchBar_dailysales);
        SearchButtonAndSearchBarPanel_dailysales.add(SearchButton_dailysales);
        SearchButtonAndSearchBarPanel_dailysales.add(ResetButton_dailysales);

        // Add Panels to Main Panel
        RightSidePanel_2.add(centerPanel_dailysales, BorderLayout.CENTER);
        RightSidePanel_2.add(SearchButtonAndSearchBarPanel_dailysales, BorderLayout.NORTH);
        add(titlePanel, BorderLayout.NORTH);
        add(RightSidePanel_2, BorderLayout.CENTER);

        // Load data from the file
        loadDailySalesData("daily_sales.txt");

        // Search Button ActionListener
        SearchButton_dailysales.addActionListener(e -> searchByDate());

        // Reset Button ActionListener
        ResetButton_dailysales.addActionListener(e -> resetTable());

        // Delete Button ActionListener
        DeleteButton_dailysales.addActionListener(e -> deleteSelectedRow());
    }

    private void loadDailySalesData(String fileName) {
        tableModel_dailysales.setRowCount(0);
        originalData = new Vector<>();
    
        Map<String, Double> dailyTotals = new LinkedHashMap<>();
        String currentDate = null;
        double currentDayTotal = 0.0;
    
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isRelevantData = false;
    
            while ((line = br.readLine()) != null) {
                line = line.trim();
    
                if (line.startsWith("=== New Order ===")) {
                    isRelevantData = true;
                    continue;
                }
    
                if (isRelevantData && line.matches("\\d{4}-\\d{2}-\\d{2}")) {
                    currentDate = line;
                    dailyTotals.putIfAbsent(currentDate, 0.0); // Initialize the date with 0 if not already present
                    continue;
                }
    
                if (line.startsWith("----------------------------")) {
                    isRelevantData = false;
                    continue;
                }
    
                if (isRelevantData && line.startsWith("Subtotal:")) {
                    String subtotalStr = line.substring(line.indexOf("₱") + 1).trim();
                    double subtotal = Double.parseDouble(subtotalStr.replace(",", ""));
                    dailyTotals.put(currentDate, dailyTotals.get(currentDate) + subtotal);
                }
            }
    
            // Add the accumulated totals to the table
            for (Map.Entry<String, Double> entry : dailyTotals.entrySet()) {
                Vector<Object> row = new Vector<>();
                row.add(entry.getKey());
                row.add("Total Sales");
                row.add("₱" + String.format("%.2f", entry.getValue()));
                tableModel_dailysales.addRow(row);
                originalData.add(row);
            }
    
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
        }
    }
    

    // Search function to filter by date
    private void searchByDate() {
        String searchDate = SearchBar_dailysales.getText().trim();
        if (searchDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a date to search.");
            return;
        }

        tableModel_dailysales.setRowCount(0);

        for (Vector<Object> row : originalData) {
            if (row.get(0).equals(searchDate)) {
                tableModel_dailysales.addRow(row);
            }
        }

        if (tableModel_dailysales.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No records found for the entered date.");
        }
    }

    // Reset the table to show all data
    private void resetTable() {
        tableModel_dailysales.setRowCount(0);
        for (Vector<Object> row : originalData) {
            tableModel_dailysales.addRow(row);
        }
    }

    // Delete the selected row
    private void deleteSelectedRow() {
        int selectedRow = DailySalesReportTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }
    
        // Get the date from the selected row in the table
        String selectedDate = (String) tableModel_dailysales.getValueAt(selectedRow, 0);
    
        // Remove the row from the table model
        tableModel_dailysales.removeRow(selectedRow);
    
        // Remove the row from originalData
        originalData.remove(selectedRow);
    
        // Now, delete the corresponding data from the file
        deleteOrderDataFromFile("daily_sales.txt", selectedDate);
    
        JOptionPane.showMessageDialog(this, "Selected order data deleted successfully.");
    }
    private void deleteOrderDataFromFile(String fileName, String dateToDelete) {
        File file = new File(fileName);
        StringBuilder fileContent = new StringBuilder();
        boolean isDeleting = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("=== New Order ===")) {
                    isDeleting = false;
                }

                if (line.equals(dateToDelete)) {
                    isDeleting = true;
                }

                if (!isDeleting) {
                    fileContent.append(line).append(System.lineSeparator());
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage());
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(fileContent.toString());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error writing to file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Daily Sales Panel");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(new dailysalePanel());
        frame.setVisible(true);
    }
}
