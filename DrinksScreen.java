import foods.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DrinksScreen extends JPanel implements ActionListener{
    Display display;
    
    //Creates the drinks menu
    JPanel drinkPanel = new JPanel(new GridLayout(0,3));
    Drinks[] drinkItems = Main.getDrinks();
    JButton foodButton;

    //Return to menu button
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
        
        //Add all drink options
        for(Drinks drink: drinkItems){
            foodButton = new JButton(drink.getFoodName());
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
            String drinkName = ((JButton)e.getSource()).getText();
            if(!drinkName.equals("Return to Menu")){
                foodAmount = ((Number)numberPicker.getValue()).intValue();

                for(Drinks drink: drinkItems){
                    if(drink.getFoodName().equals(drinkName)){
                        drink.changeAmount(foodAmount);
//                        display.updateOrder(drink.getFoodName(), drink.getAmount(), drink.getPrice());
                    }
                }
            }
        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}
