import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.*;

public class SnacksPanel extends JPanel {
    private CreateOrderPanel createOrderPanel;  // Reference to CreateOrderPanel

    public SnacksPanel(CardLayout cardLayout, JPanel cardPanel, CreateOrderPanel createOrderPanel) {
        this.createOrderPanel = createOrderPanel;
        setLayout(new BorderLayout());

        // Menu Panel (center)
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(3, 3, 20, 20)); // 3 rows x 2 columns grid
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Arrays for menu item labels, image paths, and prices
        try (BufferedReader reader = new BufferedReader(new FileReader("snacks.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String name = parts[0];
                    int price = Integer.parseInt(parts[1]);
                    String imagePath = parts[2];

                    menuPanel.add(createMenuItem(name, imagePath, price));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading menu file: " + e.getMessage());
        }
        add(menuPanel, BorderLayout.CENTER);
    }

    private JPanel createMenuItem(String labelText, String imagePath, int prices) {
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

        JPanel ControlAndPricePanel = new JPanel();
        ControlAndPricePanel.setLayout(new BorderLayout());

        // Price label

        JTextField priceLabel = new JTextField("₱" + prices, JLabel.CENTER);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 18));

        ControlAndPricePanel.add(priceLabel, BorderLayout.WEST);

        // Control buttons
        JPanel controlsPanel = new JPanel();
        JButton plusButton = new JButton("+");
        JButton minusButton = new JButton("-");
        JTextField quantityField = new JTextField("0", 3);
        quantityField.setHorizontalAlignment(JTextField.CENTER);
        quantityField.setEditable(false);

        plusButton.addActionListener(e -> {
            int qty = Integer.parseInt(quantityField.getText()) + 1;
            quantityField.setText(String.valueOf(qty));
        });

        minusButton.addActionListener(e -> {
            int qty = Integer.parseInt(quantityField.getText());
            if (qty > 0) {
                quantityField.setText(String.valueOf(qty - 1));
            }
        });

        JButton addButton = new JButton("Add");
        addButton.setFont(new Font("Arial", Font.PLAIN, 14));
        addButton.addActionListener(e -> {
            int quantity = Integer.parseInt(quantityField.getText());
            if (quantity > 0) {
                createOrderPanel.addItemToOrder("SNACKS",labelText, String.valueOf(prices), quantity);
            } else {
                JOptionPane.showMessageDialog(this, "Quantity must be greater than 0.", "Invalid Quantity", JOptionPane.ERROR_MESSAGE);
            }
            quantityField.setText("0");
        });
        controlsPanel.add(minusButton);
        controlsPanel.add(quantityField);
        controlsPanel.add(plusButton);
        controlsPanel.add(addButton);
        ControlAndPricePanel.add(controlsPanel, BorderLayout.EAST);

        // Add button
        itemPanel.add(imageLabel, BorderLayout.CENTER);
        itemPanel.add(titleLabel, BorderLayout.NORTH);
        itemPanel.add(ControlAndPricePanel, BorderLayout.SOUTH);

        return itemPanel;
    }

    public static void main(String[] args) {
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);
        
        // Create the order panel
        CreateOrderPanel createOrderPanel = new CreateOrderPanel();
        cardPanel.add(createOrderPanel, "orderPanel");

        SnacksPanel snacksPanel = new SnacksPanel(cardLayout, cardPanel, createOrderPanel);
        cardPanel.add(snacksPanel, "snacksmenu");

        JFrame frame = new JFrame("snacks menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(cardPanel);
        frame.setVisible(true);
    }
}
