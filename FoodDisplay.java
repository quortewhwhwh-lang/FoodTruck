import foods.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;

public class FoodDisplay extends JPanel implements ActionListener{
    //Instance Var.
    Display display;
    String displayTitle;
    FoodItem[] foods;

    GridBagConstraints gbc = new GridBagConstraints();

    //Title: Mains, Entrees, Desserts, Drinks
    JLabel title = new JLabel();

    //Food options
    JPanel foodsPanel = new JPanel(new GridLayout(0,3));
    JButton foodButton;
    Orders newOrder;
    private static Orders[] UsersOrders = new Orders[Main.getfoodTotalAmount()];

    //Selects the amount of food items
    JPanel selectAmount = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JLabel amountText = new JLabel("Amount: ");

    SpinnerNumberModel model = new SpinnerNumberModel(1, 0, 10, 1);
    JSpinner numberPicker = new JSpinner(model);

    JLabel info = new JLabel("To REMOVE an order, set 'Amount' to 0");

    //Return to Menu (Redirect to MenuDisplay class)
    JButton returnToMenu = new JButton("Return to Menu");

    public FoodDisplay(Display d, String t, FoodItem[] f){
        display = d;
        displayTitle = t;
        foods = f;
        setLayout(new GridBagLayout());

        title.setText(displayTitle);
        title.setFont(new Font("Monospaced", Font.BOLD, 30));
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(title, gbc);

        //Foods Buttons
        for(FoodItem food: foods){
            foodButton = new JButton(food.getFoodName());
            foodButton.addActionListener(this);
            foodsPanel.add(foodButton);
        }
        gbc.gridy = 1;
        add(foodsPanel, gbc);

        //Select food amount
        gbc.gridy = 2;
        add(selectAmount, gbc);
        selectAmount.add(amountText);
        selectAmount.add(numberPicker);
        info.setFont(new Font("Monospaced", Font.ITALIC, 15));
        selectAmount.add(info);

        //Return to Menu button
        returnToMenu.addActionListener(this);
        gbc.gridy = 3;
        add(returnToMenu, gbc);
    }

    public void clearUsersOrders(){
        Arrays.fill(UsersOrders, null);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == returnToMenu){
            display.changeDisplay(display.MENU);
        }
        //When a user presses a food button
        else if(e.getSource() instanceof JButton){
            //gets JButton name
            String foodName = ((JButton)e.getSource()).getText();
            //gets food amount
            int foodAmount = ((Number)numberPicker.getValue()).intValue();
            //default
            FoodItem newFoodItem = foods[0];

            //Finds the exact food the user wants
            for(FoodItem food: foods){
                if(food.getFoodName().equals(foodName)){
                   newFoodItem = food;
                   break;
                }
            }

            //Add or update the order
            for(int i = 0; i < UsersOrders.length; i++){
                if(UsersOrders[i] != null){
                    //Checks if the order is already on display
                    Orders userOrder = UsersOrders[i];
                    if(newFoodItem.getFoodName().equals(userOrder.getFoodName())){
                        if(foodAmount == 0){
                            display.removeOrder(userOrder);
                            UsersOrders[i] = null;
                        } else {
                            FoodItem userOrderFoodItem = userOrder.getFoodItem();
                            userOrderFoodItem.setAmount(foodAmount);
                            userOrder.updateOrder(userOrderFoodItem.getAmount(), userOrderFoodItem.getPrice());
                        }
                        break;
                    }
                } else {
                    if(foodAmount != 0){
                        newOrder = new Orders(newFoodItem);

                        newFoodItem.setAmount(foodAmount);
                        newOrder.updateOrder(newFoodItem.getAmount(), newFoodItem.getPrice());

                        display.addOrder(newOrder);
                        UsersOrders[i] = newOrder;
                        break;
                    }
                }
            }
        }
    }  
}