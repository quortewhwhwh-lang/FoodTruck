import foods.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Display extends JFrame implements ActionListener{
    MenuDisplay menuDisplay = new MenuDisplay(this);

    Mains[] foodMains = Main.getMains();
    Entrees[] foodEntrees = Main.getEntrees();
    Desserts[] foodDesserts = Main.getDesserts();
    Drinks[] foodDrinks = Main.getDrinks();

    FoodDisplay entreesDisplay = new FoodDisplay(this, "Entrees", foodEntrees);
    FoodDisplay mainsDisplay = new FoodDisplay(this, "Mains", foodMains);
    FoodDisplay dessertsDisplay = new FoodDisplay(this, "Desserts", foodDesserts);
    FoodDisplay drinksDisplay = new FoodDisplay(this, "Drinks", foodDrinks);

    //User can order again after checking out
    JPanel orderAgainPanel = new JPanel(new GridLayout(0, 1));
    JButton reorder = new JButton("Order Again?");
    JLabel message = new JLabel("THANK YOU FOR ORDERING FROM US!");

    public final int MENU = 0;
    public final int ENTREES = 1;
    public final int MAINS = 2;
    public final int DESSERTS = 3;
    public final int DRINKS = 4;

    GridBagConstraints gbc = new GridBagConstraints();
    //Left Screen;
    JPanel leftScreen = new JPanel(new GridBagLayout());
    JLabel orderTitle = new JLabel("YOUR ORDER");
    //Orders made by user is add in this panel:
    JPanel foodItemsPanel = new JPanel(new GridLayout(0, 1, 0, 10));
    //Receipt
    JPanel receiptPanel = new JPanel(new GridLayout(0, 1, 0, 10));
    JLabel subtotal = new JLabel("SUBTOTAL: ");
    JLabel tax = new JLabel("TAX: ");
    JLabel total = new JLabel("TOTAL: ");

    //Right Screen;
    JPanel foodTruckPanel = new JPanel(new GridBagLayout());
    GameImage truckImage = new GameImage("foodtruck.png", 0.20);


    public Display(){
        setLayout(new BorderLayout());
        add(leftScreen, BorderLayout.WEST);

        orderTitle.setFont(new Font("Monospaced", Font.BOLD, 50));
        gbc.gridy = 0;
        leftScreen.add(orderTitle, gbc);

        //Orders made by user is add in foodItemsPanel:
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        leftScreen.add(foodItemsPanel, gbc);

        //Receipt's elements
        //Will be Visible when user checksout
        gbc.gridy = 2;
        leftScreen.add(receiptPanel, gbc);
        receiptPanel.setVisible(false);

        Font font = new Font("Monospaced", Font.PLAIN, 24);
        subtotal.setFont(font);
        tax.setFont(font);
        total.setFont(new Font("Monospaced", Font.BOLD, 24));

        receiptPanel.add(subtotal);
        receiptPanel.add(tax);
        receiptPanel.add(total);

    //foodTruck
        add(foodTruckPanel, BorderLayout.EAST);

        gbc.gridy = 0;
        foodTruckPanel.add(truckImage, gbc);

        gbc.gridy = 1;
        changeDisplay(MENU);
        foodTruckPanel.add(menuDisplay, gbc);
        foodTruckPanel.add(entreesDisplay, gbc);
        foodTruckPanel.add(mainsDisplay, gbc);
        foodTruckPanel.add(dessertsDisplay, gbc);
        foodTruckPanel.add(drinksDisplay, gbc);

        reorder.addActionListener(this);
        orderAgainPanel.add(reorder);
        message.setFont(new Font("Monospaced", Font.BOLD, 24));
        orderAgainPanel.add(message);
        foodTruckPanel.add(orderAgainPanel, gbc);


        setBounds(0, 0, 1000, 800);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void addOrder(Orders order){
        foodItemsPanel.add(order);
        //update the screen
        repaint();
        revalidate();
    }

    public void removeOrder(Orders order){
        foodItemsPanel.remove(order);
        repaint();
        revalidate();
    }

    public void changeDisplay(int screen){
        menuDisplay.setVisible(false);
        entreesDisplay.setVisible(false);
        mainsDisplay.setVisible(false);
        dessertsDisplay.setVisible(false);
        drinksDisplay.setVisible(false);
        orderAgainPanel.setVisible(false);
        
        switch(screen){
            case MENU -> menuDisplay.setVisible(true);
            case ENTREES -> entreesDisplay.setVisible(true);
            case MAINS -> mainsDisplay.setVisible(true);
            case DESSERTS -> dessertsDisplay.setVisible(true);
            case DRINKS -> drinksDisplay.setVisible(true);
            default -> orderAgainPanel.setVisible(true);
        }
    }

    public void orderConfirmed(){
        //Shows Receipt
        orderTitle.setText("RECEIPT");
        receiptPanel.setVisible(true);   
        changeDisplay(-1);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == reorder){
            changeDisplay(MENU);
            orderTitle.setText("YOUR ORDER");
            receiptPanel.setVisible(false);
            foodItemsPanel.removeAll();
            entreesDisplay.clearUsersOrders();
            mainsDisplay.clearUsersOrders();
            dessertsDisplay.clearUsersOrders();
            drinksDisplay.clearUsersOrders();
        }
    }
    
}

