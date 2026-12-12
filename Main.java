import foods.*;

public class Main{
    //Creates each food object; Mains, Entrees, Desserts, Drinks
    public static final Mains[] MAINS = {
        new Mains("Pizza", 9.99),
        // new Mains("Burger", 8.99),
        // new Mains("Spaghetti", 12.99)
    };

    public static final Entrees[] ENTREES = {
        new Entrees("Fries", 3.59),
        new Entrees("Nachos", 7.39),
        new Entrees("McDonald's", 20.99),
        new Entrees("Hotdog", 3.99)
    };
    
    public static final Desserts[] DESSERTS = {
        new Desserts("Ice cream", 4.99),
        new Desserts("Mochi",  5.50),
        new Desserts("Chocolate cake", 7.99),
        new Desserts("Apple pie", 6.99),
        new Desserts("Cookies", 2.99),
        new Desserts("Brownies", 4.25),
        new Desserts("Waffles", 8.99)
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

    public static final int foodTotalAmount = MAINS.length + ENTREES.length + DESSERTS.length + DRINKS.length;

    public static final FoodItem[] FOOD_ITEMS = new FoodItem[foodTotalAmount];

    

    public static void main(String[] args){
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
        new Display();
    }
    //New idea: have Main control the when to swtich screen
    //Call updateDisplay() here from the display class

    public static Drinks[] getDrinks(){
        return DRINKS;
    }

    public static Mains[] getMains(){
        return MAINS;
    }

    public static Entrees[] getEntrees(){
        return ENTREES;
    }

    public static Desserts[] getDesserts(){
        return DESSERTS;
    }

    public static FoodItem[] getFoodItems(){
        return FOOD_ITEMS;
    }

    public static int getfoodTotalAmount(){
        return foodTotalAmount;
    }
}