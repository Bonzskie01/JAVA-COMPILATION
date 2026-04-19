import java.awt.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LeftSideNavPanel extends JPanel {
    
    public LeftSideNavPanel(CardLayout cardLayout, JPanel cardlJPanel){
        setLayout(new BorderLayout());

        JPanel TitlePanel = new JPanel(new BorderLayout());
        TitlePanel.setBackground(Color.PINK);
        
        JLabel admintitle = new JLabel("TASTE AND SEE", SwingConstants.CENTER);
        admintitle.setFont(new Font("Arial", Font.BOLD, 24));
        admintitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));

        JLabel ProductTitle = new JLabel("Product  Management", SwingConstants.CENTER);
        ProductTitle.setFont(new Font("Arial", Font.PLAIN, 16));

        TitlePanel.add(admintitle, BorderLayout.NORTH);
        TitlePanel.add(ProductTitle, BorderLayout.SOUTH);
        String emptySpace = "  ";
        JPanel sidenavPanel = new JPanel();
        sidenavPanel.setBackground(Color.PINK);
        sidenavPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        sidenavPanel.setLayout(new GridLayout(20, 1, 5, 5)); // Added spacing
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        JButton searchdeleteupdatebutton = CreateAButtonWithText("Edit Product");
        searchdeleteupdatebutton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed( ActionEvent e){
                cardLayout.show(cardlJPanel, "searchdeleteupdatepanel");
            }
        });
        sidenavPanel.add(searchdeleteupdatebutton);
        JButton addproductButton = CreateAButtonWithText("Add Product");
        addproductButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed( ActionEvent e){
                cardLayout.show(cardlJPanel,"addproductpanel");
            }
        });
        sidenavPanel.add(addproductButton);
        JButton dailysalesButton = CreateAButtonWithText("Daily Sales");
        dailysalesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                cardLayout.show(cardlJPanel, "DailysalePanel");
            }
        });
        sidenavPanel.add(dailysalesButton);
        JButton MonthlyButton = CreateAButtonWithText("Monthly Sales");
        MonthlyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                cardLayout.show(cardlJPanel, "monthlysalePanel");
            }
        });
        sidenavPanel.add(MonthlyButton);
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));
        sidenavPanel.add(CreateAButtonWithText(emptySpace));

        JButton saveChangesButton = new JButton("Log out");
        saveChangesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Window window = SwingUtilities.getWindowAncestor(LeftSideNavPanel.this);
                if (window != null) {
                    window.dispose(); // Close the parent window

                }
                Login login = new Login();
                login.setVisible(true);
            }
        });
        sidenavPanel.add(saveChangesButton);
        

        add(TitlePanel, BorderLayout.NORTH);
        add(sidenavPanel, BorderLayout.CENTER);
    }
    public static JButton CreateAButtonWithText(String buttonLabel) {

        JButton managementButton = new JButton(buttonLabel);
        managementButton.setContentAreaFilled(false); // Removes the background fill
        managementButton.setBorderPainted(false);    // Removes the border
        managementButton.setFocusPainted(false);     // Removes focus border
        managementButton.setOpaque(false);          
        managementButton.setFont(new Font("Arial", Font.BOLD,20)); // Adjusted font size
        managementButton.setForeground(Color.BLACK); // Text color
        // managementButton.setBackground(Color.BLUE); // Background color
        managementButton.setFocusPainted(false); // Remove focus border on click
        managementButton.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        return managementButton;
    }
    public static void main(String[] args){
        CardLayout cardLayout = new CardLayout();
        JPanel carJPanel = new JPanel(cardLayout);
        TasteAndSeeGUI tasteAndSeeGUI = new TasteAndSeeGUI();
        LeftSideNavPanel leftSideNavPanel = new LeftSideNavPanel(cardLayout, carJPanel);
        leftSideNavPanel.setVisible(true);

    }

}
