import foods.Mains;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DrinksScreen extends JPanel implements ActionListener{
    Display display;
    Mains mains;

    JPanel drinkPanel = new JPanel(new GridLayout(0,3));

    final String[] drinkItems = {"Coke", "Pepsi", "Sprite"};
    JButton foodButton;
    final double[] drinkPrices = {3.59, 7.39, 20.99};

    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");

    //Selects the amount of food items
    JLabel amountText = new JLabel("Amount: ");;

    SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 10, 1);
    JSpinner numberPicker = new JSpinner(model);
    int foodAmount;

    public DrinksScreen(Display d){
        display = d;
        setLayout(new BorderLayout());

        //Adds food options
        for(String element: drinkItems){
            foodButton = new JButton(element);
            foodButton.addActionListener(this);
            drinkPanel.add(foodButton);
        }

        add(drinkPanel, BorderLayout.CENTER);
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
                    case "Coke" -> price = drinkPrices[0];
                    case "Pepsi" -> price = drinkPrices[1];
                    case "Sprite" -> price = drinkPrices[2];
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
