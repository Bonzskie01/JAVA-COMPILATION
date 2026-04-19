import java.awt.*;
import javax.swing.*;

public class Admin extends JFrame {
    public Admin() {
        // Load the image for the background
        ImageIcon backgroundIcon = new ImageIcon("logo2.png");
        Image backgroundImage = backgroundIcon.getImage();

        // Create main frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        // Create a custom JPanel to display the background image with transparency
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Cast Graphics to Graphics2D for advanced control
                Graphics2D g2d = (Graphics2D) g;

                // Set the transparency to 50% for the image
                float alpha = 0.2f; // 20% transparency
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));

                // Draw the background image with transparency
                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);

                // Reset transparency to fully opaque for other components
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            }
        };
        backgroundPanel.setLayout(new GridBagLayout()); // Set layout for the panel

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;
        gbc.gridx = 0;

        // Set a uniform dimension for buttons and text fields
        Dimension componentSize = new Dimension(200, 30);

        // Title Label
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel("Admin Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        backgroundPanel.add(titleLabel, gbc);

        // Username Label
        gbc.gridy = 1;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        usernameLabel.setForeground(Color.BLACK);
        backgroundPanel.add(usernameLabel, gbc);

        // Username Text Field
        gbc.gridy = 2;
        JTextField usernameField = new JTextField();
        usernameField.setFont(new Font("Serif", Font.PLAIN, 18));
        usernameField.setPreferredSize(componentSize);
        backgroundPanel.add(usernameField, gbc);

        // Password Label
        gbc.gridy = 3;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        passwordLabel.setForeground(Color.BLACK);
        backgroundPanel.add(passwordLabel, gbc);

        // Password Text Field
        gbc.gridy = 4;
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Serif", Font.PLAIN, 18));
        passwordField.setPreferredSize(componentSize);
        passwordField.setEchoChar('•');
        backgroundPanel.add(passwordField, gbc);

        // Show/Hide Password Checkbox
        gbc.gridy = 5;
        JCheckBox showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.setFont(new Font("Serif", Font.PLAIN, 15));
        showPasswordCheckBox.setOpaque(false);
        showPasswordCheckBox.setForeground(Color.BLACK);
        showPasswordCheckBox.setFocusPainted(false);
        backgroundPanel.add(showPasswordCheckBox, gbc);

        // Show/Hide Password Action Listener
        showPasswordCheckBox.addActionListener(e -> {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0); // Show password
            } else {
                passwordField.setEchoChar('•'); // Hide password
            }
        });

        // Login Button
        gbc.gridy = 6;
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Serif", Font.PLAIN, 16));
        loginButton.setPreferredSize(componentSize);
        loginButton.setBackground(new Color(83, 130, 96));
        loginButton.setForeground(Color.WHITE);
        backgroundPanel.add(loginButton, gbc);

        // Login Button Action Listener
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.equals("admin") && password.equals("admin123")) {
                JOptionPane.showMessageDialog(this, "Login Successful! Welcome, Admin.");
                this.dispose();

                AdminPage adminPage = new AdminPage();
                adminPage.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials. Try again.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Back Button
        gbc.gridy = 7;
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Serif", Font.PLAIN, 16));
        backButton.setPreferredSize(componentSize);
        backButton.setBackground(new Color(130, 130, 130));
        backButton.setForeground(Color.WHITE);
        backgroundPanel.add(backButton, gbc);

        // Back Button Action Listener
        backButton.addActionListener(e -> {
            this.dispose();
        });

        // Add background panel to frame
        this.add(backgroundPanel);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Admin::new);
    }
}
