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
    
    
    public catCharacter(String name, String skillName, String skillDesc, int baseATK, int baseHP, int baseDEF, int range) {
        super(name, skillName, skillDesc, baseATK, baseHP, baseDEF, range);
    }

    @Override
    public void heal() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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
    
}
