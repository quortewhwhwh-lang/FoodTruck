import foods.*;

public class Main{
    public static void main(String[] args){
        //Max amount of food is 100;
        Mains[] mains = new Mains[100];
        Entrees[] entrees = new Entrees[100];
        Drinks[] drinks = new Drinks[100];
        Desserts[] desserts = new Desserts[100];

        //Examples:
        mains[0] = new Mains("Pizza", 1, 10.99);
        mains[1] = new Mains("Burger", 2, 12.99);
        
        new Display();
    }
}