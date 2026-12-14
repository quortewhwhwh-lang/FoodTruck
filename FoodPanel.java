import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FoodPanel extends JPanel implements ActionListener{
    //Instance Var.
    Display display;
    String displayTitle;
    FoodItem[] foods;

    GridBagConstraints gbc = new GridBagConstraints();

    Font font = new Font("Monospaced", Font.BOLD, 24);

    //Title: Mains, Entrées, Desserts, Drinks
    JLabel title = new JLabel();

    //Food options
    JPanel foodsPanel = new JPanel(new GridLayout(0,3));
    JButton foodButton;

    //Selects the amount of food items
    JPanel selectAmount = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JLabel amountText = new JLabel("Amount: ");
    SpinnerNumberModel model;
    JSpinner numberPicker;

    JCheckBox removeCheckBox = new JCheckBox("Remove Order");
    private boolean isRemoveOrder = false;
    JButton clearAll = new JButton("Clear ALL");

    //Return to Menu (Redirect to MenuDisplay class)
    JButton returnToMenu = new JButton("Return to Menu");

    public FoodPanel(Display d, String t, FoodItem[] f){
        display = d;
        displayTitle = t;
        foods = f;
        setLayout(new GridBagLayout());

        title.setText(displayTitle);
        title.setFont(new Font("Monospaced", Font.BOLD, 50));
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(title, gbc);

        //Foods Buttons
        for(FoodItem food: foods){
            foodButton = new JButton(food.getName());
            foodButton.setFont(font);
            foodButton.addActionListener(this);
            foodsPanel.add(foodButton);
        }
        gbc.gridy = 1;
        add(foodsPanel, gbc);

        //Select food amount
        gbc.gridy = 2;
        add(selectAmount, gbc);
        amountText.setFont(font);
        selectAmount.add(amountText);
        model = new SpinnerNumberModel(1, 1, 1000, 1);
        numberPicker = new JSpinner(model);
        numberPicker.setFont(font);
        selectAmount.add(numberPicker);

        removeCheckBox.addItemListener(e -> {
            isRemoveOrder = removeCheckBox.isSelected();
        });
        removeCheckBox.setFont(font);
        selectAmount.add(removeCheckBox);

        clearAll.addActionListener(this);
        clearAll.setFont(font);
        clearAll.setBackground(Color.red);
        selectAmount.add(clearAll);

        //Return to Menu button
        returnToMenu.addActionListener(this);
        returnToMenu.setFont(new Font("Monospaced", Font.PLAIN, 24));
        gbc.gridy = 3;
        add(returnToMenu, gbc);
    }


    //Reset the state of "amount" picker and "remove" checkbox
    public void resetState(){
        model.setValue(1);
        removeCheckBox.setSelected(false);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == returnToMenu){
            display.changePanel(display.MENU);
        }
        else if (e.getSource() == clearAll){
            Main.clearOrder();
        }
        //When a user presses a food button
        else if(e.getSource() instanceof JButton){
            //gets JButton name
            String foodName = ((JButton)e.getSource()).getText();
            //gets food amount
            int foodAmount = ((Number)numberPicker.getValue()).intValue();
            Main.updateOrders(foodName, foodAmount, isRemoveOrder);
        }
    }  
}