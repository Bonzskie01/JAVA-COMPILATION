import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HomePage extends JFrame {
    private JButton helloButton;

    public HomePage() {
        // Create a panel with custom paintComponent to handle image resizing
        setTitle("Home Page");
        setSize(1500, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        // Custom panel for image background
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Load and draw the image
                ImageIcon imageIcon = new ImageIcon("banner.png");
                Image image = imageIcon.getImage();
                g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            }
        };

        panel.setLayout(null); // Set to null for absolute positioning
        add(panel);

        helloButton = new JButton("Tap to Start") {
            public Color defaultBackground = Color.LIGHT_GRAY; // Default background color
            public Color hoverBackground = new Color(83, 130, 96); // Hover background color

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Set background color based on hover state
                if (getModel().isRollover()) {
                    g2.setColor(hoverBackground);
                } else {
                    g2.setColor(defaultBackground);
                }

                // Draw rounded rectangle as button background
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.setColor(getForeground());
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw rounded rectangle border
                g2.setColor(Color.DARK_GRAY);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
            }
        };

        helloButton.setContentAreaFilled(false); // Disable default button content painting
        helloButton.setOpaque(false);
        helloButton.setBorderPainted(false);
        helloButton.setFont(new Font("Arial", Font.BOLD, 20));
        helloButton.setForeground(Color.BLACK); // Black text color

        // Add action listener for button action
        helloButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Close the current frame (HomePage)
                JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(helloButton);
                topFrame.dispose(); // Dispose of the current window

                TasteAndSeeGUI tasteAndSeeGUI = new TasteAndSeeGUI();
                tasteAndSeeGUI.setVisible(true);
            }
        });

        panel.add(helloButton);

        // Set up resizing behavior
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                panel.setBounds(0, 0, getWidth(), getHeight());
                int buttonWidth = getWidth() / 6; // Smaller button width
                int buttonHeight = getHeight() / 15; // Smaller button height
                helloButton.setBounds((getWidth() - buttonWidth) / 2, getHeight() - (int) (getHeight() * 0.25), buttonWidth, buttonHeight);
            }
        });

        // Initial position of button
        helloButton.setBounds(100, 300, 200, 40); // Arbitrary initial bounds
    }

    public static void main(String[] args) {
    }
}
