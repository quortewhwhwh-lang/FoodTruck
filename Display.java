import javax.swing.*;
import java.awt.*;

public class Display extends JFrame{

    GridBagConstraints gbc = new GridBagConstraints();

    JLabel menuText;
    JButton entrees;
    JButton mains;
    JButton desserts;
    JButton drinks;
    GameImage truckImage = new GameImage("foodtruck.png", 3000/4, 1300/4);

    //Left Screen;
    JPanel receiptPanel;
    //Right Screen;
    JPanel mainPanel;

    JPanel menuPanel;


    public Display(){
        setLayout(new BorderLayout());
        receiptPanel = new JPanel(new GridLayout(0, 1));
        add(receiptPanel, BorderLayout.WEST);
        mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel, BorderLayout.EAST);

        mainPanel.add(truckImage);

    //menuPanel
        menuPanel = new JPanel(new GridBagLayout());
        mainPanel.add(menuPanel);

        menuText = new JLabel("MENU");
        menuPanel.add(menuText);

        entrees = new JButton("Entrees");
        menuPanel.add(entrees);
        mains = new JButton("Mains");
        menuPanel.add(mains);
        desserts = new JButton("Desserts");
        menuPanel.add(desserts);
        drinks = new JButton("Drinks");
        menuPanel.add(drinks);




        setBounds(0, 0, 1000, 800);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
