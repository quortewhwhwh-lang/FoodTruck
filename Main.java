import java.util.Arrays;

public class Main{
    static Display display;
    //Creates each food object and sets their default values
    //Food objects seperated by Mains, Entrees, Desserts, Drinks
    public static final Mains[] MAINS = {
        new Mains("Pizza", 27.99),
        new Mains("Hamburger", 17.99),
        new Mains("Spaghetti", 18.99),
        new Mains("Beef Stew", 24.99),
        new Mains("Pasta", 14.99)
    };

    public static final Entrees[] ENTREES = {
        new Entrees("Fries", 3.59),
        new Entrees("Nachos", 7.39),
        new Entrees("Hotdog", 3.99),
        new Entrees("Dumplings", 3.49),
        new Entrees("Fresh Salads", 7.29),
        new Entrees("Guacamole", 9.99)
    };
    
    public static final Desserts[] DESSERTS = {
        new Desserts("Ice cream", 4.99),
        new Desserts("Mochi",  5.50),
        new Desserts("Chocolate cake", 7.99),
        new Desserts("Apple pie", 6.99),
        new Desserts("Cookies", 2.99),
        new Desserts("Brownies", 4.25),
        new Desserts("Waffles", 8.99),
        new Desserts("Mango Sticky Rice", 9.99)
    };

    public static final Drinks[] DRINKS = {
        new Drinks("Coke", 2.99),
        new Drinks("Pepsi", 2.99),
        new Drinks("Sprite", 2.99),
        new Drinks("Coffee", 2.79),
        new Drinks("Iced tea", 3.49),
        new Drinks("Bubble tea", 6.99),
        new Drinks("Matcha", 5.79),
        new Drinks("Water", 1.99)
    };

    public static final int TOTAL_FOOD_AMOUNT = MAINS.length + ENTREES.length + DESSERTS.length + DRINKS.length;
    public static final FoodItem[] FOOD_ITEMS = new FoodItem[TOTAL_FOOD_AMOUNT];
    public static FoodItem[] usersOrders = new FoodItem[TOTAL_FOOD_AMOUNT];
    private static final int TAX_PERCENTAGE = 13;

    private static boolean orderedEntireMenu = false;
    private static int totalNumOfFoods = 0;

    public static void main(String[] args){
        //Puts every food options into one Array
        for(int i = 0; i < MAINS.length; i++){
            FOOD_ITEMS[i] = MAINS[i];
        }
        for(int i = 0; i < ENTREES.length; i++){
            FOOD_ITEMS[MAINS.length + i] = ENTREES[i];
        }
        for(int i = 0; i < DESSERTS.length; i++){
            FOOD_ITEMS[MAINS.length + ENTREES.length + i] = DESSERTS[i];
        }
        for(int i = 0; i < DRINKS.length; i++){
            FOOD_ITEMS[MAINS.length + ENTREES.length + DESSERTS.length + i] = DRINKS[i];
        }

        //Creates the display
        display = new Display();
    }

    //Handles with the orders
    public static void updateOrders(String foodName, int foodAmount, boolean isRemoveOrder){
        FoodItem newOrder = FOOD_ITEMS[0];
        for(FoodItem food: FOOD_ITEMS){
            if(food.getName().equals(foodName)){
                newOrder = food;
            }
        }

        for(int i = 0; i < usersOrders.length; i++){
            //Checks if the order is already on display
            if(usersOrders[i] != null){
                FoodItem userOrder = usersOrders[i];
                //Order already added
                if(userOrder.getName().equals(foodName)){
                    if(isRemoveOrder){
                        //Removes order
                        userOrder.resetAmount();
                        usersOrders[i] = null;
                    } else {
                        //Changes to new food amount
                        userOrder.changeAmount(foodAmount);
                    }
                    break;
                }
            } else {
                //New order to be added
                if(!isRemoveOrder){
                    newOrder.changeAmount(foodAmount);
                    usersOrders[i] = newOrder;
                    break;
                }
            }
        }

        display.updateOrders(usersOrders);
    }

    public static void clearOrder(){
        for(FoodItem order: FOOD_ITEMS){
            if(order != null){
                order.resetAmount();
            }
        }
        Arrays.fill(usersOrders, null);
        display.updateOrders(usersOrders);
        display.resetState();
    }

    public static void checkout(){
        double subtotal = 0;
        totalNumOfFoods = 0;

        int counter = 0;
        for(FoodItem order: usersOrders){
            if(order != null){
                subtotal += order.getTotalPrice();
                totalNumOfFoods += order.getAmount();
            } else {
                counter++;
            }
        }
        orderedEntireMenu = counter == 0;

        if(subtotal == 0){
            //No orders were made
            display.speechBubble("Hey! Please order something before you confirm.");
        } else {    
            double tax = (TAX_PERCENTAGE/100.0) * subtotal;
            double total = subtotal + tax;
            display.printReceipt(subtotal, TAX_PERCENTAGE, tax, total);
        }
    }

    public static int getTotalNumOfFoods(){
        return totalNumOfFoods;
    }

    public static boolean getOrderedEntireMenu(){
        return orderedEntireMenu;
    }
}