package com.Inventory;

import static org.junit.Assert.*;
import org.junit.Test;


public class ItemTest {


    @Test(expected = IllegalArgumentException.class)
    public void negativQuantityItem(){

        Item x = new Item(-1,"hej", 2);

    }

    @Test(expected = IllegalArgumentException.class)
    public void negativWarningLowItem(){
        Item x = new Item(2,"hej", -3);
    }


    @Test(expected = IllegalArgumentException.class)
    public void negativeTakeItem(){

        Item item = new Item(10, "apa",2);

        item.decreaseAmount(-1);

    }

    
    
}
