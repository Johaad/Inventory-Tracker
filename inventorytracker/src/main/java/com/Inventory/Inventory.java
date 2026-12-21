package com.Inventory;
import java.util.Map;

import java.util.HashMap;



public class Inventory  {

    private  Map<String, Item> inventory;



    public Inventory(){

        this.inventory = new HashMap<>();

    }

    public boolean getItem(Item item){

        if(inventory.containsKey(item.getItemName())){

            return true;
        }

        return false;

    }

    public void addItem(Item item){

        if(!getItem(item)){

            inventory.put(item.getItemName(), item);

        }else{

            inventory.put(item.getItemName(), item);
            
        }

    }
    
    public void increaseItemAmount(Item item, int amount){

        if(!getItem(item) || amount < 0){
            throw new IllegalArgumentException("Item is not in inventory or negative parameter");
        }else{

            inventory.get(item.getItemName()).increaseAmount(amount);


        }



    }

    




}



    
  


