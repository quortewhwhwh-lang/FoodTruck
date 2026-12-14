//Parent class for Mains, Entrees, Desserts, Drinks class
public class FoodItem{
    private final String name;
    private final double price;
    private double totalPrice;
    private int amount;

    public FoodItem(String n, double p){
        name = n;
        price = p;
    }

    public String getName(){
        return name;
    }

    public void resetAmount(){
        amount = 0;
    }

    public void changeAmount(int a){
        amount += a;
    }
    public int getAmount(){
        return amount;
    }

    public double getTotalPrice(){
        totalPrice = price * amount;
        return totalPrice;
    }
}
