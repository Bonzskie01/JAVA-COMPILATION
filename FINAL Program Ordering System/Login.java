import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class Login extends JFrame{
    public Login() {
        // Create frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Create a container for the login phase
        JPanel containerPanel = new JPanel();
        containerPanel.setLayout(new BorderLayout());
        containerPanel.setBackground(new Color(0, 0, 0)); // Light background for container
        containerPanel.setBorder(BorderFactory.createLineBorder(Color.black));

        // Right side login form panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(new Color(222, 184, 135));
        formPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel titleLabel = new JLabel("LOG IN");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 50));
        formPanel.add(titleLabel, gbc);

        // Username label and text field
        gbc.gridy = 1;
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        formPanel.add(usernameLabel, gbc);

        gbc.gridy = 2;
        JTextField usernameField = new JTextField(15);
        usernameField.setFont(new Font("Serif", Font.PLAIN, 16));
        usernameField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1)); // Bold border
        addPlaceholderToTextField(usernameField, "Input Username");
        formPanel.add(usernameField, gbc);

        // Password label and password field
        gbc.gridy = 3;
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Serif", Font.PLAIN, 18));
        formPanel.add(passwordLabel, gbc);

        gbc.gridy = 4;
        JPasswordField passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("Serif", Font.PLAIN, 16));
        passwordField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1)); // Bold border
        addPlaceholderToPasswordField(passwordField, "Input Password");
        formPanel.add(passwordField, gbc);

        // Checkbox to show/hide password
        gbc.gridy = 5;
        JCheckBox showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.setFont(new Font("Serif", Font.PLAIN, 14));
        formPanel.add(showPasswordCheckBox, gbc);
        showPasswordCheckBox.setBackground(new Color(222, 184, 135));

        // Add action listener to checkbox
        showPasswordCheckBox.addActionListener((ActionEvent e) -> {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0); // Show password
            } else {
                passwordField.setEchoChar('•'); // Hide password
            }
        });

        // Login button
        gbc.gridy = 6;
        JButton loginButton = new JButton("LOGIN");
        loginButton.setFont(new Font("Serif", Font.PLAIN, 18));
        loginButton.setBackground(new Color(83, 130, 96));
        loginButton.setPreferredSize(new Dimension(150, 25));
        loginButton.setFocusPainted(false);
        formPanel.add(loginButton, gbc);

        // "Login as Admin" button
        gbc.gridy = 7;
        JButton adminLoginButton = new JButton("Login as Admin");
        adminLoginButton.setFont(new Font("Allerdisplay", Font.PLAIN, 12));
        // adminLoginButton.setContentAreaFilled(false); // No background
        adminLoginButton.setBorderPainted(false); // No border
        adminLoginButton.setForeground(Color.BLACK); // Blue text color
        adminLoginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        adminLoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed( ActionEvent e){
                dispose();
                Admin admin = new Admin();
            }
        });
        formPanel.add(adminLoginButton, gbc);

        // Add form panel to the container panel
        containerPanel.add(formPanel, BorderLayout.CENTER);

        // Left side logo panel
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(new Color(222, 184, 135));
        logoPanel.setPreferredSize(new Dimension(500, 400)); // Adjust logo panel size to fit large logo
        logoPanel.setLayout(new BorderLayout());

        // Load the image from the absolute path
        ImageIcon imageIcon = new ImageIcon("logo.png");

        // Check if the image loaded properly
        if (imageIcon.getIconWidth() == -1) {
            System.out.println("Image not found!");
            JLabel errorLabel = new JLabel("Error: Image not found!");
            logoPanel.add(errorLabel, BorderLayout.CENTER); // Display error message
        } else {
            // Resize image to make it 3 times larger
            Image image = imageIcon.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH); // 3x larger
            imageIcon = new ImageIcon(image);

            JLabel imageLabel = new JLabel(imageIcon);
            logoPanel.add(imageLabel, BorderLayout.WEST);
        }

        // Add the logo panel and container panel to the frame
        add(logoPanel, BorderLayout.WEST);
        add(containerPanel, BorderLayout.CENTER);

        // Make sure the form resizes and stretches when the window size changes
        setResizable(true); // Allow resizing the window
        setVisible(true);

        loginButton.addActionListener(e -> {
            try {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
        
                if (username.isEmpty() || password.isEmpty()) {
                    throw new IllegalArgumentException("Both Username and Password fields are required.");
                }
        
                if (username.equals("user1") && password.equals("password1")) {
                    JOptionPane.showMessageDialog(this, "Login Successful");
                    dispose(); // Close the login frame
        
                    // Open HomePage on the EDT
                    SwingUtilities.invokeLater(() -> {
                        HomePage homePage = new HomePage();
                        homePage.setVisible(true);
                    });
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Username or Password. Please try again.", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        
    }

    // Method to check username and password from a text file
    private static boolean checkCredentials(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("credentials.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] credentials = line.split(" "); // Assuming space-separated username and password
                if (credentials.length == 2 && credentials[0].equals(username) && credentials[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading credentials file");
        }
        return false; // Return false if no match found
    }

    // Add placeholder text to JTextField
    private static void addPlaceholderToTextField(JTextField field, String placeholder) {
        field.setForeground(Color.GRAY);
        field.setText(placeholder);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                }
            }
        });
    }

    // Add placeholder text to JPasswordField
    private static void addPlaceholderToPasswordField(JPasswordField field, String placeholder) {
        field.setForeground(Color.GRAY);
        field.setText(placeholder);
        field.setEchoChar((char) 0); // Show placeholder text
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•'); // Set normal echo char
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                    field.setEchoChar((char) 0); // Show placeholder text
                }
            }
        });
    }

    public static void main(String[] args) {
        Login login = new Login();
    }
}
