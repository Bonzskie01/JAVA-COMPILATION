import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TasteAndSeeGUI extends JFrame {

    private JPanel cardPanel;
    private CardLayout cardLayout = new CardLayout();
    private CreateOrderPanel createOrderPanel = new CreateOrderPanel();
    private DrinksPanel drinksMenu = new DrinksPanel(cardLayout, cardPanel, createOrderPanel);
    private SnacksPanel snacksPanel = new SnacksPanel(cardLayout, cardPanel, createOrderPanel);
    private RiceMealsPanel riceMealsMenu = new RiceMealsPanel(cardLayout, cardPanel, createOrderPanel);
    private Coffee coffePanel = new Coffee(cardLayout, cardPanel, createOrderPanel);
    
    public TasteAndSeeGUI() {
        setSize(1500, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(MainMenu(), "MainMenu");
        cardPanel.add(drinksMenu, "drinksMenu");
        cardPanel.add(riceMealsMenu, "riceMealsMenu");
        cardPanel.add(snacksPanel, "snacksPanel");
        cardPanel.add(coffePanel, "coffeMenu");
        cardLayout.show(cardPanel, "MainMenu");

        JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton LogOutButton = new JButton("Log out");
        LogOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed( ActionEvent e){
                dispose();
    
                Login login = new Login();
                login.setVisible(true);
            }
        });
        navigationPanel.add(LogOutButton);
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                cardLayout.show(cardPanel,"MainMenu");
            }
        });
        navigationPanel.add(backButton);

        add(navigationPanel, BorderLayout.SOUTH);
        add(createOrderPanel, BorderLayout.EAST);
        add(cardPanel, BorderLayout.CENTER);
        setVisible(true);
    }    
    private JPanel MainMenu() {
        JPanel MainMenuPanel = new JPanel();
        MainMenuPanel.setPreferredSize(new Dimension(500, 500));
        MainMenuPanel.setLayout(new GridLayout(2, 3, 5, 10));
        MainMenuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel[] menuContainer = new JPanel[4];
        menuContainer[0] = createMenuItem("RICE MEALS", "chikenMenu.png");
        menuContainer[1] = createMenuItem("DRINKS", "drinksMenu.jpg");
        menuContainer[2] = createMenuItem("SNACKS", "snacksMenu.jpg");
        menuContainer[3] = createMenuItem("COFFEE", "coffeMenu.jpeg");
        for (JPanel panel : menuContainer) {
            MainMenuPanel.add(panel);
        }
        IfImageIsClicked(menuContainer, cardLayout, cardPanel);

        return MainMenuPanel;
    }
    public static JPanel createMenuItem(String labelText, String imagePath) {
        JPanel panel = new JPanel(new BorderLayout());

        ImageIcon icon = new ImageIcon(imagePath);
        Image originalImage = icon.getImage();
        Image resizedImage = originalImage.getScaledInstance(500, 500, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(resizedImage);

        JButton imgButton = new JButton(resizedIcon);
        imgButton.setPreferredSize(new Dimension(150, 150));

        JLabel textLabel = new JLabel(labelText, JLabel.CENTER);
        textLabel.setFont(new Font("Arial", Font.BOLD, 18));
        textLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        panel.add(imgButton, BorderLayout.CENTER);
        panel.add(textLabel, BorderLayout.SOUTH);

        return panel;
    }
    public static void IfImageIsClicked(JPanel[] MenuContainer, CardLayout cardLayout, JPanel cardPanel) {
        for (int i = 0; i < MenuContainer.length; i++) {
            final int index = i;
            JPanel panel = MenuContainer[i];

            JButton imgButton = (JButton) panel.getComponent(0);
            imgButton.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (index == 0) {
                        cardLayout.show(cardPanel, "riceMealsMenu");
                    } else if (index == 1) {                        
                        cardLayout.show(cardPanel, "drinksMenu");
                    } else if (index == 2) {
                        cardLayout.show(cardPanel,"snacksPanel");
                    } else if (index == 3) {
                        cardLayout.show(cardPanel, "coffeMenu");
                    }
                }
            });
        }
    }
    public static void main(String[] args) {
        TasteAndSeeGUI tasteAndSeeGUI = new TasteAndSeeGUI();
    }
}
