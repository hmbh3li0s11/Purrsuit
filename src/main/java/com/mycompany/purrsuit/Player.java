package com.mycompany.purrsuit;

import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hannah, sabbie
 */
public class Player{
    private String name, type;
    protected ArrayList<Item> inventory;
    protected catCharacter chosenCat;
    
    //constructor
    public Player(){
        this.name=null;
        this.type=null;
        this.inventory=new ArrayList<>();
        this.chosenCat=null;
    }
    
    //getter
    public String getName() {
        return name;
    }
    public String getType() {
        return type;
    }
    public ArrayList<Item> getInventory() {
        return inventory;
    }
    public catCharacter getChosenCat() {
        return chosenCat;
    }
    
    //setters
    public void setName(String name) {
        this.name = name;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setChosenCat(catCharacter chosenCat) {
        this.chosenCat = chosenCat;
    }
    
    //other methods
    public void removeUnobtainedItems(){
        for(Item item:inventory){
            if(item.amount==0){
                inventory.remove(item);
            }
        }
    }
    public void petCat(catCharacter cat){
        cat.affection+=15;
    }
    public void obtainItem(Item newItem){
        boolean check = false;
        for(Item item : inventory){
            if(item.getName().equalsIgnoreCase(newItem.getName())){
                check=true;
            }
        }
        if(check==true){
            newItem.amount++;
        }else{
        inventory.add(newItem);
        }
        
    }
    public Item selectItem(String name){
        boolean found = false;
        for(Item item : inventory){
            if(item.getName().equalsIgnoreCase(name)){
                found = true;
                return item;
            }
        }
        return null;
    }

}
