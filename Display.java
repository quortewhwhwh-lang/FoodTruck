import foods.*;
import java.awt.*;
import javax.swing.*;

public class Display extends JFrame{
    MenuDisplay menuDisplay = new MenuDisplay(this);
    // EntreesScreen entreesScreen = new EntreesScreen(this);
    // MainsScreen mainsScreen = new MainsScreen(this);
    // DessertsScreen dessertsScreen = new DessertsScreen(this);
    // DrinksScreen drinksScreen = new DrinksScreen(this);
    // FoodItem[] listOrder = new FoodItem[10];
    // FoodItem[] foodItems = Main.getFoodItems();
    Mains[] foodMains = Main.getMains();
    Entrees[] foodEntrees = Main.getEntrees();
    Desserts[] foodDesserts = Main.getDesserts();
    Drinks[] foodDrinks = Main.getDrinks();

    FoodDisplay entreesDisplay = new FoodDisplay(this, "Entrees", foodEntrees);
    FoodDisplay mainsDisplay = new FoodDisplay(this, "Mains", foodMains);
    FoodDisplay dessertsDisplay = new FoodDisplay(this, "Desserts", foodDesserts);
    FoodDisplay drinksDisplay = new FoodDisplay(this, "Drinks", foodDrinks);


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
    JLabel subtotal = new JLabel("SUBTOTAL: ");
    JLabel tax = new JLabel("TAX: ");
    JLabel total = new JLabel("TOTAL: ");
    JLabel message = new JLabel("THANK YOU FOR ORDERING FROM US!");


    // JLabel[] amountItems = new JLabel[foodItems.length];

    //save each food inside orders array
    Orders[] orders = new Orders[Main.getfoodTotalAmount()];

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
        gbc.anchor = GridBagConstraints.LINE_START;
        leftScreen.add(foodItemsPanel, gbc);
        for(int i = 0; i < foodMains.length; i++){
            Orders order = new Orders(foodMains[i]);
            orders[i] = order;
            foodItemsPanel.add(order);
        }
        for(int i = 0; i < foodEntrees.length; i++){
            Orders order = new Orders(foodEntrees[i]);
            orders[i + foodMains.length] = order;
            foodItemsPanel.add(order);
        }
        for(int i = 0; i < foodDesserts.length; i++){
            Orders order = new Orders(foodDesserts[i]);
            orders[i + foodMains.length + foodEntrees.length] = order;
            foodItemsPanel.add(order);
        }
        for(int i = 0; i < foodDrinks.length; i++){
            Orders order = new Orders(foodDrinks[i]);
            orders[i + foodMains.length + foodEntrees.length + foodDesserts.length] = order;
            foodItemsPanel.add(order);
        }
        // for(Mains mains: foodMains){
        //     Orders order = new Orders(mains);
        //     foodItemsPanel.add(order);
        // }
        // for(Entrees entrees: foodEntrees){
        //     Orders order = new Orders(entrees);
        //     foodItemsPanel.add(order);
        // }
        // for(Desserts desserts: foodDesserts){
        //     Orders order = new Orders(desserts);
        //     foodItemsPanel.add(order);
        // }
        // for(Drinks drinks: foodDrinks){
        //     Orders order = new Orders(drinks);
        //     foodItemsPanel.add(order);
        // }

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
        foodTruckPanel.add(menuDisplay, gbc);
        foodTruckPanel.add(entreesDisplay, gbc);
        foodTruckPanel.add(mainsDisplay, gbc);
        foodTruckPanel.add(dessertsDisplay, gbc);
        foodTruckPanel.add(drinksDisplay, gbc);

        repaint();
        revalidate();


        setBounds(0, 0, 1000, 800);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public Orders[] getFoodOrders(){
        return orders;
    }

    public void updateOrder(String name){
        // JPanel orderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        // foodItemsPanel.add(orderPanel);

        // JLabel foodName = new JLabel();
        // JLabel amount = new JLabel();
        // JLabel price = new JLabel();

        // for(int i = 0; i < listOrder.length; i++){
        //     FoodItem food = foodItems[i];
        //     if(food.getFoodName().equals(name)){
        //         System.out.println("Ordered: " + name);
        //         //check if amount is zero
        //         if(food.getAmount() == 1){
        //             foodName.setText(name);
        //             amount.setText("x" + food.getAmount());
        //             price.setText("$" + String.format("%.2f", food.getPrice()));
        //             orderPanel.add(foodName);
        //             orderPanel.add(amount);
        //             orderPanel.add(price);
        //         } else if (food.getAmount() >= 1){
        //             amount.setText("x" + food.getAmount());
        //         }

        //         // if(food.getAmount() == 0){
        //         //     //Add new food item to list of orders
        //         //     orderPanel.add(new JLabel(name));

        //         //     amount.setText("x" + food.getAmount());
        //         //     // amountItems[i] = amount;
        //         //     orderPanel.add(amount);
        //         //     orderPanel.add(new JLabel("$" + String.format("%.2f", food.getPrice())));
        //         //     listOrder[i] = food;
                    
        //         // } else {
        //         //     // amountItems[j].setText("x" + food.getAmount());
        //         //     amount.setText("x" + food.getAmount());
        //         //     orderPanel.add(amount);
        //         // }
        //     }
        // }
    
        // repaint();
        // revalidate();
    }

    // public boolean checkIfOrdered(String name){

    // }

    public void changeScreen(int screen){
        menuDisplay.setVisible(false);
        entreesDisplay.setVisible(false);
        mainsDisplay.setVisible(false);
        dessertsDisplay.setVisible(false);
        drinksDisplay.setVisible(false);
        
        switch(screen){
            case MENU -> menuDisplay.setVisible(true);
            case ENTREES -> entreesDisplay.setVisible(true);
            case MAINS -> mainsDisplay.setVisible(true);
            case DESSERTS -> dessertsDisplay.setVisible(true);
            case DRINKS -> drinksDisplay.setVisible(true);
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

