package foods;

public class FoodItem{
    private final String foodName;
    private final double price;
    private int amount = 0;

    public FoodItem(String n, double p){
        foodName = n;
        price = p;
    }

    public String getFoodName(){
        return foodName;
    }

    public void changeAmount(int a){
        amount += a;
    }

    public int getAmount(){
        return amount;
    }

    public double getPrice(){
        return price * amount;
    }
}
