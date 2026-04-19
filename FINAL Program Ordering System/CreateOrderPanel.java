import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CreateOrderPanel extends JPanel {
    private int subtotal = 0;
    private JLabel subtotallabel = new JLabel("₱0");
    private DefaultTableModel tableModel;

    public CreateOrderPanel() {
        setSize(500, 1000);
        setPreferredSize(new Dimension(500, 1500));

        JPanel orderPanel = new JPanel();
        orderPanel.setLayout(new BorderLayout());
        orderPanel.setPreferredSize(new Dimension(500, 700));
        orderPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add title to the order panel
        JLabel orderTitle = new JLabel("Food Ordered", JLabel.CENTER);
        orderTitle.setFont(new Font("Arial", Font.BOLD, 30));
        orderPanel.add(orderTitle, BorderLayout.NORTH);

        // Table for Order List
        String[] columnNames = {"Category","Product Name", "Price", "Quantity", "Total"};
        tableModel = new DefaultTableModel(columnNames, 0);
        JTable orderTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(orderTable);
        orderPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Add subtotal, cash, and change at the bottom
        JPanel summaryPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        summaryPanel.add(new JLabel("Subtotal:"));
        summaryPanel.add(subtotallabel);

        // Add "Delete" and "Order" buttons
        JButton deleteButton = new JButton("Delete");
        JButton orderButton = new JButton("Order");
    
        summaryPanel.add(deleteButton);
        summaryPanel.add(orderButton);

        orderPanel.add(summaryPanel, BorderLayout.SOUTH);

        // Action Listener for the "Delete" button
        deleteButton.addActionListener(e -> {
            int selectedRow = orderTable.getSelectedRow();
            if (selectedRow != -1) {
                tableModel.removeRow(selectedRow);
                updateSubtotal();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        orderButton.addActionListener(e -> {
            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No items to save. Add some orders first.", "Empty Order", JOptionPane.WARNING_MESSAGE);
                return;
            }
        
            // Generate current date
            LocalDate currentDate = LocalDate.now();
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String formattedDate = currentDate.format(dateFormatter);
        
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("daily_sales.txt", true))) {
                writer.write("=== New Order ===");
                writer.newLine();
                writer.write(formattedDate);
                writer.newLine();
        
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    String productName = tableModel.getValueAt(i, 0).toString();
                    String price = tableModel.getValueAt(i, 1).toString();
                    String quantity = tableModel.getValueAt(i, 2).toString();
                    String total = tableModel.getValueAt(i, 3).toString();
        
                    writer.write(productName + " | " + price + " | " + quantity + " | " + total);
                    writer.newLine();
                }
        
                writer.write("Subtotal: " + subtotallabel.getText());
                writer.newLine();
                writer.write("----------------------------");
                writer.newLine();
        
                JOptionPane.showMessageDialog(this, "Order saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        
                // Clear the table and reset subtotal
                tableModel.setRowCount(0);
                updateSubtotal();

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving order: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(orderPanel, BorderLayout.CENTER);
    }

    // Method to add item to the order table
    public void addItemToOrder(String category ,String productName, String price, int quantity) {
        double itemPrice = Double.parseDouble(price);
        double total = itemPrice * quantity;
        Object[] row = {category ,productName, "₱" + price, quantity, "₱" + total};
        tableModel.addRow(row);
        updateSubtotal();
    }

    private void updateSubtotal() {
        subtotal = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String totalValue = tableModel.getValueAt(i, 4).toString().replace("₱", "");
            subtotal += Double.parseDouble(totalValue);
        }
        subtotallabel.setText("₱" + subtotal);
    }
}
