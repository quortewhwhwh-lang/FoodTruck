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
    JButton quit = new JButton("Leave and enjoy your meal");
    JLabel message = new JLabel("THANK YOU FOR ORDERING FROM US!");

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
    JPanel foodTruckPanel = new JPanel(new GridBagLayout());
    GameImage truckImage = new GameImage("foodtruck.png", 0.30);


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
        foodTruckPanel.add(truckImage, gbc);

        gbc.gridy = 1;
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
        gbc.gridy = 0;
        gbc.gridx = 0;
        orderAgainPanel.add(reorder, gbc);
        gbc.gridx = 1;
        orderAgainPanel.add(quit, gbc);

        message.setFont(new Font("Monospaced", Font.BOLD, 36));
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        orderAgainPanel.add(message, gbc);
        

        setBounds(0, 0, 1920, 1080);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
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

    public void changePanel(int screen){
        menuPanel.setVisible(false);
        entreesPanel.setVisible(false);
        mainsPanel.setVisible(false);
        dessertsPanel.setVisible(false);
        drinksPanel.setVisible(false);
        orderAgainPanel.setVisible(false);
        
        switch(screen){
            case MENU -> menuPanel.setVisible(true);
            case ENTREES -> entreesPanel.setVisible(true);
            case MAINS -> mainsPanel.setVisible(true);
            case DESSERTS -> dessertsPanel.setVisible(true);
            case DRINKS -> drinksPanel.setVisible(true);
            case ORDER_AGAIN -> orderAgainPanel.setVisible(true);
        }
    }

    public void popUp(){
        JOptionPane.showMessageDialog(this, "Please order the food before you confirm...");
    }

    public void resetState(){
        entreesPanel.resetState();
        mainsPanel.resetState();
        dessertsPanel.resetState();
        drinksPanel.resetState();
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

