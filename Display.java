import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Display extends JFrame implements ActionListener{
    //Array of every food items
    Mains[] foodMains = Main.MAINS;
    Entrees[] foodEntrees = Main.ENTREES;
    Desserts[] foodDesserts = Main.DESSERTS;
    Drinks[] foodDrinks = Main.DRINKS;

    //5 different panel that are toggleable 
    MenuPanel menuPanel = new MenuPanel(this);
    FoodPanel entreesPanel = new FoodPanel(this, "Entrees", foodEntrees);
    FoodPanel mainsPanel = new FoodPanel(this, "Mains", foodMains);
    FoodPanel dessertsPanel = new FoodPanel(this, "Desserts", foodDesserts);
    FoodPanel drinksPanel = new FoodPanel(this, "Drinks", foodDrinks);

    //Panel for "game" loop
    //User can order again after checking out
    JPanel orderAgainPanel = new JPanel(new GridBagLayout());
    JButton reorder = new JButton("Order Again?");
    JButton quit = new JButton("Leave and enjoy your meal!");

    public final int MENU = 0;
    public final int ENTREES = 1;
    public final int MAINS = 2;
    public final int DESSERTS = 3;
    public final int DRINKS = 4;
    public final int ORDER_AGAIN = 5;

    //For gridBagLayout
    GridBagConstraints gbc = new GridBagConstraints();

    //Left Screen:
    JPanel leftScreen = new JPanel(new GridBagLayout());
    JLabel orderTitle = new JLabel("YOUR ORDER");
    //Orders made by user is add in this panel:
    JPanel foodItemsPanel = new JPanel(new GridLayout(0, 1, 0, 10));
    //Receipt
    JPanel receiptPanel = new JPanel(new GridLayout(0, 1, 0, 10));
    JLabel subtotalLabel = new JLabel("SUBTOTAL     ");
    JLabel taxLabel = new JLabel();
    JLabel totalLabel = new JLabel("TOTAL       ");
    JLabel subtotalNum = new JLabel();
    JLabel taxNum = new JLabel();
    JLabel totalNum = new JLabel();
    //Right Screen:
    JLabel speechText = new JLabel();
    JPanel foodTruckPanel = new JPanel(new GridBagLayout());
    GameImage truckImage = new GameImage("foodtruck.png", 0.30);
    GameImage speechImage = new GameImage("speech.png", 0.30);
    private final int TRUCK = 0;
    private final int SPEECH = 1;
    


    public Display(){
        setLayout(new BorderLayout());
        //Makes the Orders/Receipt scrollable
        JScrollPane scrollPane = new JScrollPane(leftScreen);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.WEST);
    //Orders and Receipt    
        orderTitle.setFont(new Font("Monospaced", Font.BOLD, 50));
        gbc.gridy = 0;
        leftScreen.add(orderTitle, gbc);
        //Orders made by user is add in foodItemsPanel:
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.insets = new Insets(0, 20, 10, 0);
        leftScreen.add(foodItemsPanel, gbc);
        //Receipt's elements
        //Will be Visible when user checksout
        gbc.gridy = 2;
        leftScreen.add(receiptPanel, gbc);
        receiptPanel.setVisible(false);

        Font font = new Font("Monospaced", Font.BOLD, 24);
        subtotalLabel.setFont(font);
        taxLabel.setFont(font);
        totalLabel.setFont(font);
        subtotalNum.setFont(font);
        taxNum.setFont(font);
        totalNum.setFont(font);

        JPanel wrapper1 = new JPanel(new BorderLayout());
        wrapper1.add(subtotalLabel, BorderLayout.WEST);
        wrapper1.add(subtotalNum, BorderLayout.EAST);
        JPanel wrapper2 = new JPanel(new BorderLayout());
        wrapper2.add(taxLabel, BorderLayout.WEST);
        wrapper2.add(taxNum, BorderLayout.EAST);        
        JPanel wrapper3 = new JPanel(new BorderLayout());
        wrapper3.add(totalLabel, BorderLayout.WEST);
        wrapper3.add(totalNum, BorderLayout.EAST);

        receiptPanel.add(wrapper1);
        receiptPanel.add(wrapper2);
        receiptPanel.add(wrapper3);

    //Food Truck
        add(foodTruckPanel, BorderLayout.EAST); 
        gbc = new GridBagConstraints(); //Resets Constraints
        gbc.gridy = 0;
        speechText.setFont(font);
        foodTruckPanel.add(speechText, gbc);

        gbc.gridy = 1;
        changeImage(SPEECH);
        foodTruckPanel.add(truckImage, gbc);
        foodTruckPanel.add(speechImage, gbc);

        gbc.gridy = 2;
        changePanel(MENU);
        foodTruckPanel.add(menuPanel, gbc);
        foodTruckPanel.add(entreesPanel, gbc);
        foodTruckPanel.add(mainsPanel, gbc);
        foodTruckPanel.add(dessertsPanel, gbc);
        foodTruckPanel.add(drinksPanel, gbc);

        //order again panel
        foodTruckPanel.add(orderAgainPanel, gbc);
        reorder.addActionListener(this);
        quit.addActionListener(this);
        reorder.setFont(font);
        quit.setFont(font);

        gbc = new GridBagConstraints(); //Resets Constraints
        gbc.gridx = 0;
        orderAgainPanel.add(reorder, gbc);
        gbc.gridx = 1;
        orderAgainPanel.add(quit, gbc);
        

        setBounds(0, 0, 1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void changePanel(int screen){
        menuPanel.setVisible(false);
        entreesPanel.setVisible(false);
        mainsPanel.setVisible(false);
        dessertsPanel.setVisible(false);
        drinksPanel.setVisible(false);
        orderAgainPanel.setVisible(false);
        
        switch(screen){
            case MENU -> {
                menuPanel.setVisible(true);
                speechBubble("Click the buttons below to explore the menu!");
            }
            case ENTREES -> {
                entreesPanel.setVisible(true);
                speechBubble("<html>Order by selecting an amount and a food item!<br>Remove an order via the remove checkbox and then click on the food you want to remove.</html>");
            }
            case MAINS -> {
                mainsPanel.setVisible(true);
                speechBubble("<html>Order by selecting an amount and a food item!<br>Remove an order via the remove checkbox and then click on the food you want to remove.</html>");
            }
            case DESSERTS -> {
                dessertsPanel.setVisible(true);
                speechBubble("<html>Order by selecting an amount and a food item!<br>Remove an order via the remove checkbox and then click on the food you want to remove.</html>");
            }
            case DRINKS -> {
                drinksPanel.setVisible(true);
                speechBubble("<html>Order by selecting an amount and a food item!<br>Remove an order via the remove checkbox and then click on the food you want to remove.</html>");
            }
            case ORDER_AGAIN -> {
                orderAgainPanel.setVisible(true);
                if(Main.getOrderedEntireMenu()){
                    speechBubble("Wow, you ordered our entire menu! Good thing, we never run out of STOCKS. Heh get it?");
                }
                else if (Main.getTotalNumOfFoods() >= 1000){
                    speechBubble("Woah, that was a lot. Was that an order for CashOh perchance?");
                }
                else {
                    speechBubble("Thank you for ordering from us!");
                }
            }
        }
    }

    public void changeImage(int image){
        truckImage.setVisible(false);
        speechImage.setVisible(false);

        switch(image){
            case TRUCK -> truckImage.setVisible(true);
            case SPEECH -> speechImage.setVisible(true);
        }
    }

    public void speechBubble(String message){
        changeImage(SPEECH);
        speechText.setText(message);
    }

    public void speechBubble(){
        changeImage(TRUCK);
        speechText.setText("");
    }

    public void resetState(){
        entreesPanel.resetState();
        mainsPanel.resetState();
        dessertsPanel.resetState();
        drinksPanel.resetState();
    }

    public void updateOrders(FoodItem[] foodItems){
        foodItemsPanel.removeAll();
        for(FoodItem food: foodItems){
            if(food != null){
                foodItemsPanel.add(new OrderPanel(food));
            }
        }    
        repaint();
        revalidate();
    }

    public void printReceipt(double subtotal, int taxPercentage, double tax, double total){
        //Shows Receipt
        receiptPanel.setVisible(true);   
        changePanel(ORDER_AGAIN);

        orderTitle.setText("RECEIPT");
        subtotalNum.setText(String.format("$%.2f", subtotal));
        taxLabel.setText(String.format("TAX (%d%%)      ", taxPercentage));
        taxNum.setText(String.format("$%.2f", tax));
        totalNum.setText(String.format("$%.2f", total));
    }

    @Override
    public void actionPerformed(ActionEvent e){
        //Resets if want to order again
        if(e.getSource() == reorder){
            changePanel(MENU);
            orderTitle.setText("YOUR ORDER");
            receiptPanel.setVisible(false);
            foodItemsPanel.removeAll();
            Main.clearOrder();
        }

        //Closes the window
        if(e.getSource() == quit){
            dispose();
        }
    }
}

