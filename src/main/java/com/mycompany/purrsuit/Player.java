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
public class Player {
    private String name, type;
    private ArrayList<Item> inventory;
    private catCharacter chosenCat;
    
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
    public void sortItems(){
        
    }
    public void petCat(catCharacter cat){
        
    }
    public void takeItem(Item item){
        
    }
}
