import foods.*;
import java.awt.*;
import javax.swing.*;

public class Orders extends JPanel{
    //Handles the each order Item
    //This is used in display to create each order.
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
        
        add(foodName);
        add(foodAmount);
        add(foodPrice);

        setVisible(false);
    }

    // public FoodItem getFoodItem(){
    //     return food;
    // }

    public String getFoodName(){
        return name;
    }

    public void UpdateAmount(int a){
        foodAmount.setText("x" + a);
        
        repaint();
        revalidate();
    }

    public void showOrder(){
        setVisible(true);
    }
}
