import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EntreesScreen extends JPanel implements ActionListener{
    Display display;

    JPanel foodItems = new JPanel(new GridLayout(0,3));
    JButton fries = new JButton("Fries");
    JButton nachos = new JButton("Nachos");
    JButton mcDonalds = new JButton("McDonald's");

    JPanel returnMenuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    JButton returnToMenu = new JButton("Return to Menu");
    
    public EntreesScreen(Display d){
        display = d;
        setLayout(new BorderLayout());

    //Adds food options
        foodItems.add(fries);
        foodItems.add(nachos);
        foodItems.add(mcDonalds);

        fries.addActionListener(this);
        nachos.addActionListener(this);
        mcDonalds.addActionListener(this);

        add(foodItems, BorderLayout.CENTER);
    //Return to Menu button
        returnToMenu.addActionListener(this);
        returnMenuPanel.add(returnToMenu);
        add(returnMenuPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == fries){

        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}
