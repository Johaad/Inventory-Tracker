package com.Inventory;


public class Item{


    private int numberItems;
    private String name;
    private int warningLow;

    public Item(int numberItems, String name, int warningLow){

        if(numberItems < 0 || warningLow < 1){
            throw new IllegalArgumentException("Kan inte ha negativa parameter");
        }


    this.numberItems = numberItems;
    this.name = name;
    this.warningLow = warningLow;




    }



    public int getnumberItems(){

        return this.numberItems;
    }

    



}








