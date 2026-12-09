import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Display extends JFrame implements ActionListener{
    MenuScreen menuScreen = new MenuScreen(this);
    EntreesScreen entreesScreen = new EntreesScreen(this);
    MainsScreen mainsScreen = new MainsScreen(this);

    public final int MENU = 0;
    public final int ENTREES = 1;
    public final int MAINS = 2;
    public final int DESSERTS = 3;
    public final int DRINKS = 4;

    GridBagConstraints gbc = new GridBagConstraints();
    //Left Screen;
    JPanel receiptPanel;
    //Right Screen;
    JPanel mainPanel;
    GameImage truckImage = new GameImage("foodtruck.png", 3000/4, 1300/4);


    public Display(){
        setLayout(new BorderLayout());
        receiptPanel = new JPanel(new GridLayout(0, 1));
        add(receiptPanel, BorderLayout.WEST);
        mainPanel = new JPanel(new GridBagLayout());
        add(mainPanel, BorderLayout.EAST);

        gbc.gridy = 0;
        mainPanel.add(truckImage, gbc);

        gbc.gridy = 1;
        changeScreen(MENU);
        mainPanel.add(menuScreen, gbc);
        mainPanel.add(entreesScreen, gbc);
        mainPanel.add(mainsScreen, gbc);


        setBounds(0, 0, 1000, 800);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        
    }

    public void changeScreen(int screen){
        menuScreen.setVisible(false);
        entreesScreen.setVisible(false);
        mainsScreen.setVisible(false);
        
        switch(screen){
            case MENU -> menuScreen.setVisible(true);
            case ENTREES -> entreesScreen.setVisible(true);
            case MAINS -> mainsScreen.setVisible(true);
        }
    }
}

class MenuScreen extends JPanel implements ActionListener{
    Display display;

    JLabel menuText = new JLabel("MENU");
    JPanel menuPanel = new JPanel(new GridLayout(1, 0));
        JButton entrees = new JButton("Entrees");
        JButton mains = new JButton("Mains");
        JButton desserts = new JButton("Desserts");
        JButton drinks = new JButton("Drinks");
    JPanel confrimPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton confrim = new JButton("Confrim Order");

    public MenuScreen(Display d) {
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

        }

        if(e.getSource() == entrees){
            display.changeScreen(display.ENTREES);
        }
        else if(e.getSource() == mains){
            display.changeScreen(display.MAINS);
        }
        else if(e.getSource() == desserts){

        }
        else if(e.getSource() == drinks){

        }
    }
}

class EntreesScreen extends JPanel implements ActionListener, FoodScreen{
    Display display;

    JButton fries = new JButton("Fries");
    JButton nachos = new JButton("Nachos");
    JButton mcDonalds = new JButton("McDonald's");
    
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

//    public void addReturnMenu(){
//        returnToMenu.addActionListener(this);
//        returnMenuPanel.add(returnToMenu);
//        add(returnMenuPanel, BorderLayout.SOUTH);
//    }
//
//    @Override
//    public void addFoodOptions(){
//        foodItems.add(fries);
//        foodItems.add(nachos);
//        foodItems.add(mcDonalds);
//
//        fries.addActionListener(this);
//        nachos.addActionListener(this);
//        mcDonalds.addActionListener(this);
//
//        add(foodItems, BorderLayout.CENTER);
//    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == fries){

        }

        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}

class MainsScreen extends JPanel implements ActionListener, FoodScreen{
    Display display;

    JButton pizza = new JButton("Pizza");
    JButton burger = new JButton("Burger");
    JButton spaghetti = new JButton("Spaghetti");
    
    public MainsScreen(Display d){
        display = d;
        setLayout(new BorderLayout());

        foodItems.add(pizza);
        foodItems.add(burger);
        foodItems.add(spaghetti);

        pizza.addActionListener(this);
        burger.addActionListener(this);
        spaghetti.addActionListener(this);

        add(foodItems, BorderLayout.CENTER);
    //returnToMenu
        returnToMenu.addActionListener(this);
        returnMenuPanel.add(returnToMenu);
        add(returnMenuPanel, BorderLayout.SOUTH);
    }

    public void addReturnMenu(){
        returnToMenu.addActionListener(this);
        returnMenuPanel.add(returnToMenu);
        add(returnMenuPanel, BorderLayout.SOUTH);
    }

//    @Override
//    public void addFoodOptions(){
//        foodItems.add(pizza);
//        foodItems.add(burger);
//        foodItems.add(spaghetti);
//
//        pizza.addActionListener(this);
//        burger.addActionListener(this);
//        spaghetti.addActionListener(this);
//
//        add(foodItems, BorderLayout.CENTER);
//    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == returnToMenu){
            display.changeScreen(display.MENU);
        }
    }
}