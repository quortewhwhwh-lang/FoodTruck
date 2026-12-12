import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MenuDisplay extends JPanel implements ActionListener{
    Display display;

    JLabel menuText = new JLabel("MENU");
    JPanel menuPanel = new JPanel(new GridLayout(1, 0));
        JButton entrees = new JButton("Entrees");
        JButton mains = new JButton("Mains");
        JButton desserts = new JButton("Desserts");
        JButton drinks = new JButton("Drinks");
    JPanel confrimPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton confrim = new JButton("Confrim Order");

    public MenuDisplay(Display d) {
        display = d;

        setLayout(new BorderLayout());
    //Menu Text
        menuText.setFont(new Font("Monospaced", Font.BOLD, 40));
        add(menuText, BorderLayout.NORTH);
    //Menu Options    
        Font optionFont = new Font("Monospaced", Font.PLAIN, 24);
        //Set fonts
        entrees.setFont(optionFont);
        mains.setFont(optionFont);
        desserts.setFont(optionFont);
        drinks.setFont(optionFont);

        entrees.addActionListener(this);
        mains.addActionListener(this);
        desserts.addActionListener(this);
        drinks.addActionListener(this);

        menuPanel.add(entrees);
        menuPanel.add(mains);
        menuPanel.add(desserts);
        menuPanel.add(drinks);
        add(menuPanel, BorderLayout.CENTER);
    //Confrim Button    
        confrim.addActionListener(this);
        confrim.setFont(new Font("Monospaced", Font.BOLD, 24));
        confrim.setBackground(Color.GREEN);
        confrimPanel.add(confrim);
        add(confrimPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == confrim){
            display.orderConfirmed();
        }

        if(e.getSource() == entrees){
            display.changeDisplay(display.ENTREES);
        }
        else if(e.getSource() == mains){
            display.changeDisplay(display.MAINS);
        }
        else if(e.getSource() == desserts){
            display.changeDisplay(display.DESSERTS);
        }
        else if(e.getSource() == drinks){
            display.changeDisplay(display.DRINKS);
        }
    }
}
