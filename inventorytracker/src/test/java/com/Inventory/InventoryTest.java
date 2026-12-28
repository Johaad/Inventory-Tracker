package com.Inventory;

import static org.junit.Assert.*;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;

import org.junit.Test;


public class InventoryTest {

    @Test(expected = IllegalArgumentException.class)
    public void negativeIncreaseAmountItem(){
        Item x = new Item(10,"Hej", 5);

        x.increaseAmount(-1);

    }
  
    
    @Test(expected = IllegalArgumentException.class)
    public void negativeParameterTest(){

        Inventory inv = new Inventory();

         Item x = new Item(10,"Banana", 5);


        inv.addItem(x);


        inv.takeItemAmount(-1, x);

    }

     @Test
     public void addItem(){

        Inventory inv = new Inventory();

        Item banana = new Item(5, "Bananan" , 2);
        Item banan = new Item(2, "Bananan", 2);


        inv.addItem(banana);
        inv.addItem(banan);

        assertEquals(7, inv.getItemAmount(banana));
        assertEquals(1, inv.size());

     }

     @Test
     public void takeItemAmount(){

        Inventory inv = new Inventory();

        Item banana = new Item(5, "Bananan" , 2);

        inv.addItem(banana);

        inv.takeItemAmount(4, banana);

        assertEquals(1, inv.getItemAmount(banana));

     }



}
