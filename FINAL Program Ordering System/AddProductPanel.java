import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AddProductPanel extends JPanel {
    public AddProductPanel() {
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Add Product");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Add Product Sections
        mainPanel.add(createProductSection("RICE MEALS", true, false));
        mainPanel.add(createProductSection("SNACKS", true, false));
        mainPanel.add(createProductSection("COFFEE", false, true));
        mainPanel.add(createProductSection("SODA POP LEMONADE", false, true));

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel createProductSection(String title, boolean singlePrice, boolean multipleSizes) {
        JPanel sectionPanel = new JPanel();
        sectionPanel.setLayout(new BoxLayout(sectionPanel, BoxLayout.Y_AXIS));
        sectionPanel.setBorder(BorderFactory.createTitledBorder(title));
        sectionPanel.setBackground(new Color(195, 176, 145));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row.setBackground(new Color(195, 176, 145));

        JLabel nameLabel = new JLabel("Name: ");
        row.add(nameLabel);

        JTextField nameField = new JTextField(10);
        row.add(nameField);

        sectionPanel.add(row);

        // Image selection
        JPanel imagePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        imagePanel.setBackground(new Color(195, 176, 145));

        JLabel imageLabel = new JLabel("Image:");
        imagePanel.add(imageLabel);

        JTextField imagePathField = new JTextField(15);
        imagePathField.setEditable(false);
        imagePanel.add(imagePathField);

        JButton browseButton = new JButton("Browse");
        imagePanel.add(browseButton);

        browseButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                imagePathField.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });

        sectionPanel.add(imagePanel);

        JPanel pricePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pricePanel.setBackground(new Color(195, 176, 145));

        // Single price for products like Rice Meals or Snacks
        if (singlePrice) {
            JLabel priceLabel = new JLabel("Price:");
            pricePanel.add(priceLabel);

            JTextField priceField = new JTextField(5);
            pricePanel.add(priceField);
            sectionPanel.add(pricePanel);

            // Add "Add" button below fields
            JPanel buttonPanel = new JPanel();
            buttonPanel.setBackground(new Color(195, 176, 145));
            JButton addButton = new JButton("Add");
            buttonPanel.add(addButton);
            sectionPanel.add(buttonPanel);

            // Action listener for "Add" button
            addButton.addActionListener(e -> {
                String name = nameField.getText();
                String price = priceField.getText();
                String imagePath = imagePathField.getText();

                if (!name.isEmpty() && !price.isEmpty() && !imagePath.isEmpty()) {
                    saveToFile(title, name, price, imagePath, null);  // No size prices
                    JOptionPane.showMessageDialog(this, "Product added successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill out all fields and select an image.");
                }
            });

        } 
        // Multiple sizes for products like Coffee or Soda
        else if (multipleSizes) {
            JLabel sizeLabel = new JLabel("Price (for different sizes):");
            pricePanel.add(sizeLabel);

            // Size options
            String[] sizes = {"12oz", "16oz", "22oz"};
            JTextField[] sizePriceFields = new JTextField[sizes.length];  // Array to hold price fields for each size

            // Create fields for size and price
            for (int i = 0; i < sizes.length; i++) {
                JPanel sizePanel = new JPanel();
                sizePanel.setLayout(new FlowLayout(FlowLayout.LEFT));

                JLabel SizeLabel = new JLabel(sizes[i] + " Price:");
                sizePanel.add(SizeLabel);

                JTextField sizePriceField = new JTextField(5);
                sizePriceFields[i] = sizePriceField;  // Store each price field in the array
                sizePanel.add(sizePriceField);

                pricePanel.add(sizePanel);
            }
            sectionPanel.add(pricePanel);

            // Add "Add" button below fields
            JPanel buttonPanel = new JPanel();
            buttonPanel.setBackground(new Color(195, 176, 145));
            JButton addButton = new JButton("Add");
            buttonPanel.add(addButton);
            sectionPanel.add(buttonPanel);

            // Action listener for "Add" button
            addButton.addActionListener(e -> {
                String name = nameField.getText();
                String imagePath = imagePathField.getText();

                // Collect prices for each size
                String[] sizePrices = new String[sizes.length];
                for (int i = 0; i < sizes.length; i++) {
                    sizePrices[i] = sizePriceFields[i].getText();
                }

                // Validate data
                boolean valid = true;
                for (String price : sizePrices) {
                    if (price.isEmpty()) {
                        valid = false;
                        break;
                    }
                }

                if (!name.isEmpty() && valid && !imagePath.isEmpty()) {
                    saveToFile(title, name, null, imagePath, sizePrices);  // Save data with size prices
                    JOptionPane.showMessageDialog(this, "Product added successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill out all fields and select an image.");
                }
            });
        }

        return sectionPanel;
    }

    private void saveToFile(String category, String name, String price, String imagePath, String[] sizePrices) {
        String fileName;
    
        // Determine file name based on category
        switch (category) {
            case "RICE MEALS":
                fileName = "rice_meals.txt";
                break;
            case "SNACKS":
                fileName = "snacks.txt";
                break;
            case "COFFEE":
                fileName = "coffee.txt";
                break;
            case "SODA POP LEMONADE":
                fileName = "soda_pop_lemonade.txt";
                break;
            default:
                fileName = "unknown_category.txt"; // Default fallback
        }
    
        // Save data to the corresponding file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            if (sizePrices == null) {
                // Write single-price item
                writer.write(name + "|" + price + "|" + imagePath);
            } else {
                // Write multiple-size prices item
                writer.write(name + "|" + imagePath + "|" + String.join("|", sizePrices));
            }
            writer.newLine(); // Move to the next line
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving to file: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Add Product");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);
        frame.add(new AddProductPanel());
        frame.setVisible(true);
    }
}
