package foods;

public class FoodItem{
    private final String foodName;
    private final double price;
    private int amount;

    public FoodItem(String n, int a, double p){
        foodName = n;
        amount = a;
        price = p;
    }

    public String getFoodName(){
        return foodName;
    }

    public int getAmount(){
        return amount;
    }

    public double getPrice(){
        return price * amount;
    }
}
