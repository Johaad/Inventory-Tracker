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

        Item banana = new Item(2, "Banana", 2);
        Item bananaa = new Item(1, "Ban", 2);
        inventory.addItem(banana);
        inventory.addItem(bananaa);
        

        inventory.getAllLow();



    }
}
