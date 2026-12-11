import foods.FoodItem;
import foods.Mains;

import java.awt.*;
import javax.swing.*;

public class Display extends JFrame{
    MenuScreen menuScreen = new MenuScreen(this);
    EntreesScreen entreesScreen = new EntreesScreen(this);
    MainsScreen mainsScreen = new MainsScreen(this);
    DessertsScreen dessertsScreen = new DessertsScreen(this);
    DrinksScreen drinksScreen = new DrinksScreen(this);

    FoodItem[] yourOrder = new FoodItem[10];

    Mains[] mainItems = Main.getMains();

    public final int MENU = 0;
    public final int ENTREES = 1;
    public final int MAINS = 2;
    public final int DESSERTS = 3;
    public final int DRINKS = 4;

    GridBagConstraints gbc = new GridBagConstraints();
    //Left Screen;
    JPanel receiptPanel;
    JLabel receiptTitle = new JLabel("YOUR ORDER");
    //Right Screen;
    JPanel mainPanel;
    GameImage truckImage = new GameImage("foodtruck.png", 3000/4, 1300/4);


    public Display(){
        setLayout(new BorderLayout());
        receiptPanel = new JPanel(new GridLayout(0, 1));
        add(receiptPanel, BorderLayout.WEST);

        receiptTitle.setFont(new Font("Monospaced", Font.BOLD, 30));
        receiptPanel.add(receiptTitle);
    //mainPanel
        mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel, BorderLayout.EAST);

        gbc.gridy = 0;
        mainPanel.add(truckImage, gbc);

        gbc.gridy = 1;
        changeScreen(MENU);
        mainPanel.add(menuScreen, gbc);
        mainPanel.add(entreesScreen, gbc);
        mainPanel.add(mainsScreen, gbc);
        mainPanel.add(dessertsScreen, gbc);
        mainPanel.add(drinksScreen, gbc);


        setBounds(0, 0, 1000, 800);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void updateOrder(String name){
        JPanel orderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        int index = 0;
        for(Mains main: mainItems){
            if(main.getFoodName().equals(name)){
                orderPanel.add(new JLabel(name));
                orderPanel.add(new JLabel("x" + main.getAmount()));
                orderPanel.add(new JLabel("$" + String.format("%.2f", main.getPrice())));
                yourOrder[index] = main;
            }
        }



        receiptPanel.add(orderPanel);
        repaint();
        revalidate();
    }

    public void changeScreen(int screen){
        menuScreen.setVisible(false);
        entreesScreen.setVisible(false);
        mainsScreen.setVisible(false);
        dessertsScreen.setVisible(false);
        drinksScreen.setVisible(false);
        
        switch(screen){
            case MENU -> menuScreen.setVisible(true);
            case ENTREES -> entreesScreen.setVisible(true);
            case MAINS -> mainsScreen.setVisible(true);
            case DESSERTS -> dessertsScreen.setVisible(false);
            case DRINKS -> drinksScreen.setVisible(true);

        }
    }
}

