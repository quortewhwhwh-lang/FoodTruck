import foods.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EntreesScreen extends JPanel implements ActionListener{
    Display display;

    JLabel title = new JLabel("ENTREES");

    JPanel foodsPanel = new JPanel(new GridLayout(0,3));
    JButton foodButton;
    Entrees[] entreeItems = Main.getEntrees();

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

        title.setFont(new Font("Monospaced", Font.BOLD, 30));
        add(title, BorderLayout.NORTH);

    //Adds food options
        for(FoodItem entree: entreeItems){
            foodButton = new JButton(entree.getFoodName());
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
                foodAmount = ((Number)numberPicker.getValue()).intValue();

                for(FoodItem entree: entreeItems){
                    if(entree.getFoodName().equals(foodName)){
                        entree.setAmount(foodAmount);
                        display.addOrder(entree.getFoodName(), entree.getAmount(), entree.getPrice());
                    }
                }
            }
        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}
