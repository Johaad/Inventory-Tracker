package com.Inventory;

import static org.junit.Assert.*;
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






}
