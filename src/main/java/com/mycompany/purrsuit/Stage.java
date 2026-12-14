/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

import java.util.ArrayList;

/**
 *
 * @author hannah
 */
public class Stage {
    protected String name;
    private int recommendedCharacterLevel;
    protected ArrayList<Enemy> enemies;
    
    public Stage(String name, int recommendedCharacterLevel){
        this.name=name;
        this.recommendedCharacterLevel=recommendedCharacterLevel;
        this.enemies=new ArrayList<>();
    }

    //getter
    public String getName() {
        return name;
    }

    public int getRecommendedCharacterLevel() {
        return recommendedCharacterLevel;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
    
    //other methods
    public void warning(catCharacter catCharacter){
        if(catCharacter.getLevel()<recommendedCharacterLevel){
            System.out.printf("You're cat may be Underleveled! You may have a hard time completing %s \n (Recommended Level %d)", name, recommendedCharacterLevel);
        }
    }
    
    
}
