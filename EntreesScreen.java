import foods.Mains;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EntreesScreen extends JPanel implements ActionListener{
    Display display;
    Mains mains;

    JPanel foodsPanel = new JPanel(new GridLayout(0,3));

    final String[] foodItems = {"Fries", "Nachos", "McDonald's"};
    JButton foodButton;
    final double[] foodPrices = {3.59, 7.39, 20.99};

    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");

    //Selects the amount of food items
    JLabel amountText = new JLabel("Amount: ");;

    SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 10, 1);
    JSpinner numberPicker = new JSpinner(model);
    int foodAmount;
    
    public EntreesScreen(Display d){
        display = d;
        setLayout(new BorderLayout());

    //Adds food options
        for(String element: foodItems){
            foodButton = new JButton(element);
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
        if (e.getSource() instanceof JButton) {
            String foodName = ((JButton)e.getSource()).getText();
            if(!foodName.equals("Return to Menu")){
                double price = 0;
                switch(foodName){
                    case "Fries" -> price = foodPrices[0];
                    case "Nachos" -> price = foodPrices[1];
                    case "McDonald's" -> price = foodPrices[2];
                }
                foodAmount = ((Number)numberPicker.getValue()).intValue();
                mains = new Mains(foodName, foodAmount, price);
                display.addOrder(mains.getFoodName(), mains.getAmount(), mains.getPrice());
            }
        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}
