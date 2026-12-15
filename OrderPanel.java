import java.awt.*;
import javax.swing.*;

//Displays each food order
public class OrderPanel extends JPanel{
    private final FoodItem food;
    private final String name;
    private final int amount;
    private final double price;

    public JLabel foodItem = new JLabel();
    public JLabel foodPrice = new JLabel();

    public OrderPanel(FoodItem f){
        food = f;
        name = food.getName();
        amount = food.getAmount();
        price = food.getTotalPrice();

        setLayout(new BorderLayout());

        foodItem.setText(name + " x" + amount + "   ");
        foodPrice.setText("$" + String.format("%.2f", price) + "    ");

        Font font = new Font("Monospaced", Font.BOLD, 24);
        foodItem.setFont(font);
        foodPrice.setFont(font);

        add(foodItem, BorderLayout.WEST);
        add(foodPrice, BorderLayout.EAST);

        setVisible(true);
    }

    public String getFoodName(){
        return name;
    }
}
