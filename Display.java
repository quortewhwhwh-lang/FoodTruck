import java.awt.*;
import javax.swing.*;

public class Display extends JFrame{
    MenuScreen menuScreen = new MenuScreen(this);
    EntreesScreen entreesScreen = new EntreesScreen(this);
    MainsScreen mainsScreen = new MainsScreen(this);
    DessertsScreen dessertsScreen = new DessertsScreen(this);
    DrinksScreen drinksScreen = new DrinksScreen(this);

    public final int MENU = 0;
    public final int ENTREES = 1;
    public final int MAINS = 2;
    public final int DESSERTS = 3;
    public final int DRINKS = 4;

    GridBagConstraints gbc = new GridBagConstraints();
    //Left Screen;
    JPanel leftScreen = new JPanel(new GridBagLayout());
    
    //change this title to RECEIPT when user confirm order
    JLabel orderTitle = new JLabel("YOUR ORDER");
    //Orders made by user is add in this panel:
    JPanel foodItemsPanel = new JPanel(new GridLayout(0, 1, 0, 10));
    //text all caps
    JPanel receiptPanel = new JPanel();
    JLabel subtotal = new JLabel("SUBTOTAL: ");
    JLabel tax = new JLabel("TAX: ");
    JLabel total = new JLabel("TOTAL: ");
    JLabel message = new JLabel("THANK YOU FOR ORDERING FROM US!");


    //Right Screen;
    JPanel foodTruckPanel = new JPanel(new GridBagLayout());
    GameImage truckImage = new GameImage("foodtruck.png", 3000/4, 1300/4);


    public Display(){
        setLayout(new BorderLayout());
        add(leftScreen, BorderLayout.WEST);

        orderTitle.setFont(new Font("Monospaced", Font.BOLD, 30));
        gbc.gridy = 0;
        leftScreen.add(orderTitle, gbc);

        //Orders made by user is add in foodItemsPanel:
        gbc.gridy = 1;
        leftScreen.add(foodItemsPanel, gbc);

        //Receipt's elements
        //Will be visable when user checksout
        subtotal.setVisible(false);
        tax.setVisible(false);
        total.setVisible(false);
        message.setVisible(false);

        gbc.gridy = 2;
        leftScreen.add(subtotal, gbc);

        gbc.gridy = 3;
        leftScreen.add(tax, gbc);

        total.setFont(new Font("Monospaced", Font.BOLD, 20));
        gbc.gridy = 4;
        leftScreen.add(total, gbc);

        gbc.gridy = 5;
        leftScreen.add(message, gbc);

    //foodTruck
        add(foodTruckPanel, BorderLayout.EAST);

        gbc.gridy = 0;
        foodTruckPanel.add(truckImage, gbc);

        gbc.gridy = 1;
        changeScreen(MENU);
        foodTruckPanel.add(menuScreen, gbc);
        foodTruckPanel.add(entreesScreen, gbc);
        foodTruckPanel.add(mainsScreen, gbc);
        foodTruckPanel.add(dessertsScreen, gbc);
        foodTruckPanel.add(drinksScreen, gbc);

        repaint();
        revalidate();


        setBounds(0, 0, 1000, 800);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void addOrder(String name, int amount, double price){
        JPanel orderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        orderPanel.add(new JLabel(name));
        orderPanel.add(new JLabel("x" + amount));
        orderPanel.add(new JLabel("$" + String.format("%.2f", price)));

        foodItemsPanel.add(orderPanel);
        repaint();
        revalidate();
    }

    public void changeScreen(int screen){
        menuScreen.setVisible(false);
        entreesScreen.setVisible(false);
        mainsScreen.setVisible(false);
        dessertsScreen.setVisible(false);
        drinksScreen.setVisible(false);
        
        switch(screen){
            case MENU -> menuScreen.setVisible(true);
            case ENTREES -> entreesScreen.setVisible(true);
            case MAINS -> mainsScreen.setVisible(true);
            case DESSERTS -> dessertsScreen.setVisible(true);
            case DRINKS -> drinksScreen.setVisible(true);

        }
    }

    public void showReceipt(){
        orderTitle.setText("RECEIPT");
        subtotal.setVisible(true);
        tax.setVisible(true);
        total.setVisible(true);
        message.setVisible(true);
    }
}

