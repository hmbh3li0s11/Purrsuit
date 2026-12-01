/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public class Food extends Item implements Usable{
    private int satiation;
    private String flavor, size;
    
    //constructor
    public Food(String name, String description, String size, String flavor) {
        super(name, description);
        this.size=size;
        this.flavor=flavor;
        this.satiation=setSatiation();
    }
    //getter
    
    public int getSatiation() {
        return satiation;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getSize() {
        return size;
    }
    
    //setters
    private int setSatiation(){
        if(this.size.equalsIgnoreCase("small")){
            return 15;
        }else if(this.size.equalsIgnoreCase("medium")){
            return 25;
        }else if (this.size.equalsIgnoreCase("large")){
            return 50;
        }return 0;
    }
    //other methods
    @Override
    public void use(catCharacter catCharacter) {
        amount--;
        if(catCharacter.catLikes.equalsIgnoreCase(flavor)){
            catCharacter.hunger+=satiation*2;
        }else if(catCharacter.catDislikes.equalsIgnoreCase(flavor)){
            catCharacter.hunger+=0;
        }else{  
            catCharacter.hunger+=satiation;
        }
        
    }
    
}
