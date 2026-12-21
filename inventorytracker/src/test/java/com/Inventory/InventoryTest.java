package com.Inventory;

import static org.junit.Assert.*;
import org.junit.Test;


public class InventoryTest {

    @Test(expected = IllegalArgumentException.class)
    public void negativeIncreaseAmountItem(){
        Item x = new Item(10,"Hej", 5);

        x.increaseAmount(-1);

    }
  
}
