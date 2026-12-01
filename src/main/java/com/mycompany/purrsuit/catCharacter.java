/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public class catCharacter extends Character{
    protected String catBreed,catPersonality,catLikes,catDislikes, evolution;
    protected int affection,hunger;
    private int maxAffection;
    private static int maxHunger;
    protected Accessories[] accessorySlots;
    
    //constructor
    public catCharacter(String name, String skillName, String skillDesc, int baseATK, int baseHP, int baseDEF, int range, String catBreed, String catPersonality, String catLikes, String catDislikes) {
        super(name, skillName, skillDesc, baseATK, baseHP, baseDEF, range);
        this.catBreed=catBreed;
        this.catPersonality=catPersonality;
        this.catLikes=catLikes;
        this.catDislikes=catDislikes;
        this.evolution="Base";
        this.accessorySlots= new Accessories[3];
    }

    //getters

    public String getCatBreed() {
        return catBreed;
    }

    public String getCatPersonality() {
        return catPersonality;
    }

    public String getCatLikes() {
        return catLikes;
    }

    public String getCatDislikes() {
        return catDislikes;
    }

    public String getEvolution() {
        return evolution;
    }

    public int getAffection() {
        return affection;
    }

    public int getHunger() {
        return hunger;
    }

    public int getMaxAffection() {
        return maxAffection;
    }

    public static int getMaxHunger() {
        return maxHunger;
    }

    public Accessories[] getAccessorySlots() {
        return accessorySlots;
    }
    
    //other methods
    @Override
    public void heal() {
        if(this.evolution.equalsIgnoreCase("base")){
            hp+=0.05*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(this.evolution.equalsIgnoreCase("advanced")){
            hp+=0.10*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(this.evolution.equalsIgnoreCase("extraAdvanced")){
            hp+=0.15*baseHP;
            System.out.printf("%s has healed!",name);
        }
    }
    @Override
    public void turnEffect() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void skill() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void displayInfo() {
        System.out.printf("Name: %s \n Breed %s \n Personality: %s \n Likes: %s \n Dislikes: %s \n  Current Evolution: %s \n ");
    }
    public void evolve(){
        
    }
    public void encouragementPlease(){
        
    }
    
}
