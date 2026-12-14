/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public abstract class Item implements Usable{
    private String name, description;
    protected int amount;
    
    //constructor
    public Item(String name, String description){
        this.name=name;
        this.description=description;
        this.amount=0;
    }
    
    //getters
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getAmount() {
        return amount;
    }
    
    //other methods
    public void remove(){
        amount--;
    }
    
}
