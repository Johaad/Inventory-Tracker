package com.Inventory;

/**
 * Hello world!
 *
 */
public class App {
    Inventory inventory; 

    public static void main( String[] args )
    {
        
        Inventory inventory = new Inventory();

        Item banana = new Item(5, "Banana", 2);
        inventory.addItem(banana);
        

        inventory.takeItemAmount(5, banana);



    }
}
