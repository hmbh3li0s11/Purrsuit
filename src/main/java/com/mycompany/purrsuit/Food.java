/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public class Food extends Item{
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
        if(size.equalsIgnoreCase("small")){
            return 15;
        }else if(size.equalsIgnoreCase("medium")){
            return 25;
        }else if (size.equalsIgnoreCase("large")){
            return 50;
        }return 0;
    }
    //other methods
    @Override
    public void use(Player player, catCharacter catCharacter) {
        if(catCharacter.getHunger()<100){
        amount--;
        player.removeUnobtainedItems();
        if(catCharacter.catLikes.equalsIgnoreCase(flavor)){
            catCharacter.hunger+=satiation*2;
            System.out.printf("%s loved the food! Satiation effect doubles! (%d)", catCharacter.getName(), satiation*2);
        }else if(catCharacter.catDislikes.equalsIgnoreCase(flavor)){
            catCharacter.hunger+=0;
             System.out.printf("%s does not like the food. No satiation effect (%d)", catCharacter.getName(), 0);
        }else{  
            catCharacter.hunger+=satiation;
             System.out.printf("%s was given %s, fullness increases! (%d)", catCharacter.getName(), getName(), satiation);
        }
        }else{
            System.out.printf("%s is not hungry right meow...",catCharacter.getName());
        }
        
    }
    
}
