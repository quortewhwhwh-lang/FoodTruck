import foods.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FoodDisplay extends JPanel implements ActionListener{
    Display display;
    private final String displayTitle;
    FoodItem[] foods;

    //Title: Mains, Entrees, Desserts, Drinks
    JLabel title = new JLabel();

    //Food options
    JPanel foodsPanel = new JPanel(new GridLayout(0,3));
    JButton foodButton;
    Orders order;

    //Return to Menu (Redirect to MenuDisplay class)
    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");

    //Selects the amount of food items
    JLabel amountText = new JLabel("Amount: ");

    SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 10, 1);
    JSpinner numberPicker = new JSpinner(model);
    int foodAmount;

    public FoodDisplay(Display d, String t, FoodItem[] f){
        display = d;
        displayTitle = t;
        foods = f;
        setLayout(new BorderLayout());

        title.setText(displayTitle);
        title.setFont(new Font("Monospaced", Font.BOLD, 30));
        add(title, BorderLayout.NORTH);

        //Foods Buttons
        for(FoodItem food: foods){
            foodButton = new JButton(food.getFoodName());
            foodButton.addActionListener(this);
            foodsPanel.add(foodButton);
        }
        add(foodsPanel, BorderLayout.CENTER);

        //Return to Menu button
        returnToMenu.addActionListener(this);
        returnMenuPanel.add(returnToMenu);

        returnMenuPanel.add(amountText);
        returnMenuPanel.add(numberPicker);
        add(returnMenuPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        //When a user presses any button
        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
        else if(e.getSource() instanceof JButton){
            String foodName = ((JButton)e.getSource()).getText();
            foodAmount = ((Number)numberPicker.getValue()).intValue();

            Orders[] orders = display.getFoodOrders();
            for(Orders order: orders){
                if(order.getFoodName().equals(foodName)){
                    order.showOrder();
                    order.UpdateAmount(foodAmount);
                }
            }

            // for(FoodItem food: foods){
            //     if(food.getFoodName().equals(foodName)){
            //         //Add order
            //         order = new Orders(food);

            //         food.changeAmount(foodAmount);
            //         display.updateOrder(food.getFoodName());
            //     }
            // }

            
        }
    }  
}