import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class SearchDeleteUpdatePanel extends JPanel {
    public SearchDeleteUpdatePanel() {
        setLayout(null); // Set layout manager to null for absolute positioning

        JLabel searchLabel = new JLabel("Search Name:");
        searchLabel.setBounds(20, 20, 100, 25);
        add(searchLabel);

        JTextField searchField = new JTextField();
        searchField.setBounds(130, 20, 200, 25);
        add(searchField);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(350, 20, 100, 25);
        add(searchButton);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 70, 100, 25);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(130, 70, 200, 25);
        add(nameField);

        JLabel priceLabel1 = new JLabel("Price 1:");
        priceLabel1.setBounds(20, 110, 100, 25);
        add(priceLabel1);

        JTextField priceField1 = new JTextField();
        priceField1.setBounds(130, 110, 200, 25);
        add(priceField1);

        JLabel priceLabel2 = new JLabel("Price 2:");
        priceLabel2.setBounds(20, 150, 100, 25);
        add(priceLabel2);

        JTextField priceField2 = new JTextField();
        priceField2.setBounds(130, 150, 200, 25);
        add(priceField2);

        JLabel priceLabel3 = new JLabel("Price 3:");
        priceLabel3.setBounds(20, 190, 100, 25);
        add(priceLabel3);

        JTextField priceField3 = new JTextField();
        priceField3.setBounds(130, 190, 200, 25);
        add(priceField3);

        JLabel imagePathLabel = new JLabel("Image Path:");
        imagePathLabel.setBounds(20, 230, 100, 25);
        add(imagePathLabel);

        JTextField imagePathField = new JTextField();
        imagePathField.setBounds(130, 230, 200, 25);
        add(imagePathField);

        JButton fileChooserButton = new JButton("Browse");
        fileChooserButton.setBounds(350, 230, 100, 25);
        add(fileChooserButton);

        JLabel fileLabel = new JLabel("File:");
        fileLabel.setBounds(20, 270, 100, 25);
        add(fileLabel);

        JTextField fileField = new JTextField();
        fileField.setBounds(130, 270, 200, 25);
        fileField.setEditable(false);
        add(fileField);

        JButton updateButton = new JButton("Update");
        updateButton.setBounds(20, 310, 100, 25);
        add(updateButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(150, 310, 100, 25);
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fileName = fileField.getText();
                if (fileName.isEmpty()) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "No record to delete. Please search first.");
                    return;
                }
        
                String searchTerm = searchField.getText().trim();
                if (searchTerm.isEmpty()) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Please enter a name to delete.");
                    return;
                }
        
                try {
                    File tempFile = new File("temp.txt");
                    boolean recordDeleted = false;
        
                    try (BufferedReader br = new BufferedReader(new FileReader(fileName));
                         BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {
                        String line;
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts.length > 0 && parts[0].equalsIgnoreCase(searchTerm)) {
                                recordDeleted = true; // Mark the record as deleted
                                continue; // Skip writing this record
                            }
                            bw.write(line);
                            bw.newLine();
                        }
                    }
        
                    if (recordDeleted) {
                        File originalFile = new File(fileName);
                        if (originalFile.delete()) {
                            if (tempFile.renameTo(originalFile)) {
                                JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Record deleted successfully.");
                                // Clear the fields after successful deletion
                                searchField.setText("");
                                nameField.setText("");
                                priceField1.setText("");
                                priceField2.setText("");
                                priceField3.setText("");
                                imagePathField.setText("");
                                fileField.setText("");
                            } else {
                                JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Failed to rename the temporary file.");
                            }
                        } else {
                            JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Failed to delete the original file.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "No matching record found to delete.");
                    }
        
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Error deleting file: " + ex.getMessage());
                }
            }
        });
        add(deleteButton);

        fileChooserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Select a file");
                int returnValue = fileChooser.showOpenDialog(SearchDeleteUpdatePanel.this);
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    imagePathField.setText(selectedFile.getAbsolutePath());
                }
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchTerm = searchField.getText();
                boolean found = false;
                List<String> files = Arrays.asList("coffee.txt", "rice_meals.txt", "snacks.txt", "soda_pop_lemonade.txt");

                for (String fileName : files) {
                    try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
                        String line;
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts.length >= 3 && parts[0].equalsIgnoreCase(searchTerm)) {
                                nameField.setText(parts[0].trim());
                                fileField.setText(fileName);
                                imagePathField.setText(parts[1].trim());
                                // Handle prices
                                priceField1.setText(parts.length > 1 ? parts[2].trim() : "");
                                priceField2.setText(parts.length > 2 ? parts[3].trim() : "");
                                priceField3.setText(parts.length > 3 ? parts[4].trim() : "");
                                

                                found = true;
                                break;
                            }
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Error reading file: " + ex.getMessage());
                    }

                    if (found) break;
                }

                if (!found) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "No match found!");
                    nameField.setText("");
                    priceField1.setText("");
                    priceField2.setText("");
                    priceField3.setText("");
                    imagePathField.setText("");
                    fileField.setText("");
                }
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fileName = fileField.getText();
                if (fileName.isEmpty()) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "No record to update. Please search first.");
                    return;
                }

                String name = nameField.getText().trim();
                String price1 = priceField1.getText().trim();
                String price2 = priceField2.getText().trim();
                String price3 = priceField3.getText().trim();
                String imagePath = imagePathField.getText().trim();

                if (name.isEmpty() || price1.isEmpty() || imagePath.isEmpty()) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Required fields must be filled.");
                    return;
                }

                try {
                    File tempFile = new File("temp.txt");
                    try (BufferedReader br = new BufferedReader(new FileReader(fileName));
                         BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {
                        String line;
                        while ((line = br.readLine()) != null) {
                            String[] parts = line.split("\\|");
                            if (parts[0].equalsIgnoreCase(searchField.getText())) {
                                // Write updated record
                                bw.write(name + "|" + imagePath + "|" + price1 + "|" + price2 + "|" + price3);
                            } else {
                                // Write unchanged records
                                bw.write(line);
                            }
                            bw.newLine();
                        }
                    }

                    File originalFile = new File(fileName);
                    if (originalFile.delete()) {
                        tempFile.renameTo(originalFile);
                        JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Record updated successfully.");
                    } else {
                        JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Failed to update record.");
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(SearchDeleteUpdatePanel.this, "Error updating file: " + ex.getMessage());
                }
            }
        });

        // Update and delete button logic remains unchanged

        setVisible(true);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Search, Update, Delete Panel");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new SearchDeleteUpdatePanel());
        frame.setVisible(true);
    }
}
