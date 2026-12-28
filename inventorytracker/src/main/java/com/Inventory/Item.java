package com.Inventory;


public class Item {


    private int amountItems;
    private String name;
    private int warningLow;

    public Item(int amountItems, String name, int warningLow){

        if(amountItems < 0 || warningLow < 1){
            throw new IllegalArgumentException("Kan inte ha negativa parameter");
        }


    this.amountItems = amountItems;
    this.name = name;
    this.warningLow = warningLow;




    }



    public int getAmountItems(){

        return this.amountItems;
    }


    public String getItemName(){

        return this.name;

    }

    public void increaseAmount(int amount){

        if(amount < 0){
            throw new IllegalArgumentException("Amount can't be negative");
        }

        amountItems += amount;


    }


    public void decreaseAmount(int amount){

        if(amount > this.amountItems || amount < 0){

            throw new IllegalArgumentException("Parameter value too high");

        }else{

            this.amountItems -= amount;

            if(this.amountItems <= warningLow){

                System.out.println("Warning stock is getting low, items left: " + this.amountItems);

            }


        }

    }


    public int getWarningLow(){
        return warningLow;

    }

    public boolean isLow(){

        if(this.getWarningLow() >= this.getAmountItems()){

        return true;
        }else{
            return false;
        }
    }

    public String toString(){

        StringBuilder sb = new StringBuilder();
        sb.append(name);
  

        return sb.toString();


    }

}








