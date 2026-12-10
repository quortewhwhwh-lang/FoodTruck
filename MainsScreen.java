import foods.Mains;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MainsScreen extends JPanel implements ActionListener{
    Display display;
    Mains mains;

    JPanel foodsPanel = new JPanel(new GridLayout(0,3));

    final String[] foodItems = {"Pizza", "Burger", "Spaghetti"};
    JButton foodButton;
    final double[] foodprices = {9.99, 8.99, 12.99};

    //Return to Menu
    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");

    //Selects the amount of food items
    JLabel amountText = new JLabel("Amount: ");;

    SpinnerNumberModel model = new SpinnerNumberModel(1, 1, 10, 1);
    JSpinner numberPicker = new JSpinner(model);
    int foodAmount;
    
    public MainsScreen(Display d){
        display = d;
        setLayout(new BorderLayout());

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
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            String foodName = ((JButton)e.getSource()).getText();
            if(!foodName.equals("Return to Menu")){
                double price = 0;
                switch(foodName){
                    case "Pizza" -> price = foodprices[0];
                    case "Burger" -> price = foodprices[1];
                    case "Spaghetti" -> price = foodprices[2];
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
