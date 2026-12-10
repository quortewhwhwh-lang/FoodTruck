import foods.Mains;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MainsScreen extends JPanel implements ActionListener{
    Display display;
    Mains mains;

    JPanel foodsPanel = new JPanel(new GridLayout(0,3));

    String[] foodItems = {"Pizza", "Burger", "Spaghetti"};
    JButton foodButton;

    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");
    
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
        add(returnMenuPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            String foodName = ((JButton)e.getSource()).getText();
            if(!foodName.equals("Return to Menu")){
                mains = new Mains(foodName, 1, 6.99);
                display.addOrder(mains.getFoodName(), mains.getAmount(), mains.getPrice());
            }
        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}
