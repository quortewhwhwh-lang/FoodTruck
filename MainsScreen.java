import foods.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class MainsScreen extends JPanel implements ActionListener{
    Display display;

    JPanel foodsPanel = new JPanel(new GridLayout(0,3));
    JButton foodButton;
    Mains[] mainItems = Main.getMains();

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

        for(Mains main: mainItems){
            foodButton = new JButton(main.getFoodName());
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
                foodAmount = ((Number)numberPicker.getValue()).intValue();

                for(Mains mainItem: mainItems){
                    if(mainItem.getFoodName().equals(foodName)){
                        mainItem.setAmount(foodAmount);
                        display.addOrder(mainItem.getFoodName(), mainItem.getAmount(), mainItem.getPrice());
                    }
                }
            }
        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}
