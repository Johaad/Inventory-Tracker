package com.Inventory;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Iterator;



public class Inventory  {

    private int size;

    private  Map<String, Item> inventory;



    public Inventory(){

        this.inventory = new HashMap<>();
        this.size = 0 ;

    }

    public Boolean contains(Item item){

        if(inventory.containsKey(item.getItemName())){

            System.out.print(item.getItemName()+ ": ");
            return true;
            
        }

        return false;

    }

    public int getItemAmount(Item item){

        if(!contains(item)){
            throw new IllegalArgumentException();
        }

        return inventory.get(item.getItemName()).getAmountItems();



    }



    public void addItem(Item item){

        if(!contains(item)){

            inventory.put(item.getItemName(), item);
            size ++;

        }else{

            inventory.get(item.getItemName()).increaseAmount(item.getAmountItems());
            
        }

    }
    
    public void increaseItemAmount(Item item, int amount){

        if(!contains(item) || amount < 0){
            throw new IllegalArgumentException("Item is not in inventory or negative parameter");
        }else{

            inventory.get(item.getItemName()).increaseAmount(amount);


        }



    }


    public void takeItemAmount(int amount, Item item){

        if(!inventory.containsKey(item.getItemName()) || amount > item.getAmountItems() || amount < 0){

            throw new IllegalArgumentException("Item is not in Inventory, or illegal parameter value");


        }else{

            inventory.get(item.getItemName()).decreaseAmount(amount);

            if(item.getAmountItems() == 0){
                inventory.remove(item.getItemName());
            }


        }


    }


        public List<Item> getAllLow(){

            ArrayList<Item> list = new ArrayList<>();
            

            Iterator<Item> x = inventory.values().iterator();

                while(x.hasNext()){
                    Item item = x.next();

                    if(item.isLow()){

                        list.add(item);

                    }
                }

                for(Item E: list){
                    System.out.print(E + " är låg: ");
                }
            

            return list;
           


        }
    


        public int size(){
            return size;
        }

}



    
  


