import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FoodPanel extends JPanel implements ActionListener{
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

    //Selects the amount of food items
    JPanel selectAmount = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JLabel amountText = new JLabel("Amount: ");

    SpinnerNumberModel model = new SpinnerNumberModel(1, 0, 50, 1);
    JSpinner numberPicker = new JSpinner(model);

    JLabel info = new JLabel("To REMOVE an order, set 'Amount' to 0");

    //Return to Menu (Redirect to MenuDisplay class)
    JButton returnToMenu = new JButton("Return to Menu");

    public FoodPanel(Display d, String t, FoodItem[] f){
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
            foodButton = new JButton(food.getName());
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

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == returnToMenu){
            display.changePanel(display.MENU);
        }
        //When a user presses a food button
        else if(e.getSource() instanceof JButton){
            //gets JButton name
            String foodName = ((JButton)e.getSource()).getText();
            //gets food amount
            int foodAmount = ((Number)numberPicker.getValue()).intValue();
            Main.updateOrders(foodName, foodAmount);
        }
    }  
}