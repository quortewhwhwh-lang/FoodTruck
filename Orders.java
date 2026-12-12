import foods.*;
import java.awt.*;
import javax.swing.*;

public class Orders extends JPanel{
    //Handles the each order Item
    //This is used in display to create each order
    private FoodItem food;
    private String name;
    private int amount;
    private double price;

    public JLabel foodName = new JLabel();
    public JLabel foodAmount = new JLabel();
    public JLabel foodPrice = new JLabel();

    public Orders(FoodItem f){
        food = f;
        name = food.getFoodName();
        amount = food.getAmount();
        price = food.getPrice();

        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));

        foodName.setText(name);
        foodAmount.setText("x" + amount);
        foodPrice.setText("$" + String.format("%.2f", price));

        Font font = new Font("Monospaced", Font.BOLD, 24);
        foodName.setFont(font);
        foodAmount.setFont(font);
        foodPrice.setFont(font);
        
        add(foodName);
        add(foodAmount);
        add(foodPrice);

        setVisible(true);
    }

    public FoodItem getFoodItem(){
        return food;
    }

    public String getFoodName(){
        return name;
    }

    public void updateOrder(int amount, double price){
        foodAmount.setText("x" + amount);
        foodPrice.setText("$" + String.format("%.2f", price));
        
        repaint();
        revalidate();
    }
}
