import javax.swing.*;
import java.awt.*;

public class AdminPage extends JFrame{
    public AdminPage(){
        // Create the main JFrame
        setSize(1000,800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        
        CardLayout cardLayout = new CardLayout();
        JPanel cardlJPanel = new JPanel(cardLayout);
        cardlJPanel.setBorder(BorderFactory.createLineBorder(Color.black));

        LeftSideNavPanel leftSideNavPanel = new LeftSideNavPanel(cardLayout,cardlJPanel);
        SearchDeleteUpdatePanel searchDeleteUpdatePanel = new SearchDeleteUpdatePanel();
        AddProductPanel addProductPanel = new AddProductPanel();
        dailysalePanel DailysalePanel = new dailysalePanel();
        MonthlysalePanel monthlysalePanel = new MonthlysalePanel();
        
        JPanel leftSideBar = new JPanel();
        leftSideBar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        leftSideBar.setBackground(Color.PINK);
        leftSideBar.setLayout(new BorderLayout());
        leftSideBar.setPreferredSize(new Dimension(300, 800)); // Adjusted height for sidebar
        leftSideBar.add(leftSideNavPanel, BorderLayout.CENTER);
        
        JPanel empyJPanel = new JPanel();
        cardlJPanel.add(empyJPanel, "emptypanel");
        cardlJPanel.add(DailysalePanel, "DailysalePanel");
        cardlJPanel.add(monthlysalePanel, "monthlysalePanel");
        cardlJPanel.add(addProductPanel, "addproductpanel");
        cardlJPanel.add(searchDeleteUpdatePanel, "searchdeleteupdatepanel");

        add(cardlJPanel , BorderLayout.CENTER);
        add(leftSideBar, BorderLayout.WEST);
      
    }
    
    public static void main(String[] args) {
        AdminPage adminPage = new AdminPage();
        adminPage.setVisible(true);
    }
}
