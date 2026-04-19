import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.*;

public class DrinksPanel extends JPanel {

    private CreateOrderPanel createOrderPanel;  // Reference to CreateOrderPanel

    public DrinksPanel(CardLayout cardLayout, JPanel cardPanel, CreateOrderPanel createOrderPanel) {
        this.createOrderPanel = createOrderPanel;  // Set reference to CreateOrderPanel
        setLayout(new BorderLayout());

        // Menu Panel (center)
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(3, 2, 20, 20)); // 3 rows x 2 columns grid
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Reading menu data from a file (coffee.txt)
        try (BufferedReader reader = new BufferedReader(new FileReader("soda_pop_lemonade.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 5) { // Expecting at least name, imagePath, and 3 sizes with prices
                    String name = parts[0];
                    String imagePath = parts[1];
                    String size12ozPrice = parts[2];
                    String size16ozPrice = parts[3];
                    String size22ozPrice = parts[4];

                    // Adding the menu item to the panel
                    menuPanel.add(createMenuItem(name, imagePath, size12ozPrice, size16ozPrice, size22ozPrice));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading menu file: " + e.getMessage());
        }
        add(menuPanel, BorderLayout.CENTER);
    }

    private JPanel createMenuItem(String labelText, String imagePath, String size12ozPrice, String size16ozPrice, String size22ozPrice) {
        JPanel itemPanel = new JPanel();
        itemPanel.setLayout(new BorderLayout());
        itemPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
    
        // Load and resize the image
        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(img));
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
    
        // Item title
        JLabel titleLabel = new JLabel(labelText, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
    
        JPanel controlAndPricePanel = new JPanel();
        controlAndPricePanel.setLayout(new BorderLayout());
    
        // Price Panel
        JPanel pricePanel = new JPanel(new GridLayout(1, 3));
        JLabel size12ozLabel = new JLabel("12oz: ₱" + size12ozPrice);
        JLabel size16ozLabel = new JLabel("16oz: ₱" + size16ozPrice);
        JLabel size22ozLabel = new JLabel("22oz: ₱" + size22ozPrice);
        pricePanel.add(size12ozLabel);
        pricePanel.add(size16ozLabel);
        pricePanel.add(size22ozLabel);
        controlAndPricePanel.add(pricePanel, BorderLayout.NORTH);
    
        // Controls Panel
        JPanel controlsPanel = new JPanel(new GridLayout(1, 3));
    
        // Controls for each size
        JTextField size12ozQuantityField = createSizeControl(controlsPanel, size12ozPrice, "12oz", labelText);
        JTextField size16ozQuantityField = createSizeControl(controlsPanel, size16ozPrice, "16oz", labelText);
        JTextField size22ozQuantityField = createSizeControl(controlsPanel, size22ozPrice, "22oz", labelText);
    
        controlAndPricePanel.add(controlsPanel, BorderLayout.CENTER);
    
        // Add to Order Button
        JButton addToOrderButton = new JButton("Add to Order");
        addToOrderButton.addActionListener(e -> {
            int qty12oz = Integer.parseInt(size12ozQuantityField.getText());
            int qty16oz = Integer.parseInt(size16ozQuantityField.getText());
            int qty22oz = Integer.parseInt(size22ozQuantityField.getText());
    
            // Add 12oz to order if quantity > 0
            if (qty12oz > 0) {
                createOrderPanel.addItemToOrder("SODA POP LEMONADE",labelText + " (12oz)", size12ozPrice, qty12oz);
            }
    
            // Add 16oz to order if quantity > 0
            if (qty16oz > 0) {
                createOrderPanel.addItemToOrder("SODA POP LEMONADE",labelText + " (16oz)", size16ozPrice, qty16oz);
            }
    
            // Add 22oz to order if quantity > 0
            if (qty22oz > 0) {
                createOrderPanel.addItemToOrder("SODA POP LEMONADE",labelText + " (22oz)", size22ozPrice, qty22oz);
            }
    
            // Reset quantities to 0 after adding
            size12ozQuantityField.setText("0");
            size16ozQuantityField.setText("0");
            size22ozQuantityField.setText("0");
        });
    
        controlAndPricePanel.add(addToOrderButton, BorderLayout.SOUTH);
    
        // Assemble the item panel
        itemPanel.add(imageLabel, BorderLayout.CENTER);
        itemPanel.add(titleLabel, BorderLayout.NORTH);
        itemPanel.add(controlAndPricePanel, BorderLayout.SOUTH);
    
        return itemPanel;
    }
    
    private JTextField createSizeControl(JPanel controlsPanel, String sizePrice, String sizeLabel, String itemName) {
        JPanel sizeControlPanel = new JPanel(new BorderLayout());
        JTextField quantityField = new JTextField("0", 3);
        quantityField.setHorizontalAlignment(JTextField.CENTER);
        quantityField.setEditable(false);
    
        JButton minusButton = new JButton("-");
        minusButton.addActionListener(e -> {
            int quantity = Integer.parseInt(quantityField.getText());
            if (quantity > 0) {
                quantity--;
                quantityField.setText(String.valueOf(quantity));
            }
        });
    
        JButton plusButton = new JButton("+");
        plusButton.addActionListener(e -> {
            int quantity = Integer.parseInt(quantityField.getText()) + 1;
            quantityField.setText(String.valueOf(quantity));
        });
    
        sizeControlPanel.add(quantityField, BorderLayout.CENTER);
        sizeControlPanel.add(minusButton, BorderLayout.WEST);
        sizeControlPanel.add(plusButton, BorderLayout.EAST);
    
        controlsPanel.add(sizeControlPanel);
        return quantityField;
    }
    
    public static void main(String[] args) {
        JFrame frame = new JFrame("Coffee Menu");
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);

        // Create an instance of CreateOrderPanel
        CreateOrderPanel createOrderPanel = new CreateOrderPanel();

        DrinksPanel drinksPanel = new DrinksPanel(cardLayout, cardPanel, createOrderPanel);
        cardPanel.add(drinksPanel, "DrinksMenu");
        cardPanel.add(createOrderPanel, "CreateOrder");

        // Add the card panel to the frame
        frame.add(cardPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setVisible(true);
    }
}
