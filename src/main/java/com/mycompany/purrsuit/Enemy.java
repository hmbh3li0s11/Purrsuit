/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public class Enemy extends Character implements AffectionSource{
    private String type;
    protected int affectionReward;
    protected TreasureChest chest;
    private boolean heals=false;
    public Enemy(String name, String type, String skillName, String skillDesc, int baseATK, int baseHP, int baseDEF, TreasureChest chest, boolean heals) {
        super(name, skillName, skillDesc, baseATK, baseHP, baseDEF);
        this.type=type;
        this.affectionReward=setAffectionReward();
        this.chest=chestReward(chest);
        this.heals=heals;
    }
    
    //getter

    public String getType() {
        return type;
    }

    public int getAffectionReward() {
        return affectionReward;
    }
    
    //setter
    public final TreasureChest chestReward(TreasureChest chest){
        if(type.equalsIgnoreCase("Boss")){
            return chest;
        }return null;
    }
    @Override
    public final int setAffectionReward() {
        if(type.equalsIgnoreCase("Elite")){
            return level+(4);
        }else if(type.equalsIgnoreCase("Normal")){
            return level+1;
        }return 0;
    }
    
    //other methods
    @Override
    public void heal() {
        if(type.equalsIgnoreCase("normal")){
            hp+=0.05*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(type.equalsIgnoreCase("elite")){
            hp+=0.10*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(type.equalsIgnoreCase("boss")){
            hp+=0.15*baseHP;
            System.out.printf("%s has healed!",name);
        }
    }

    @Override
    public void turnEffect() {
        if(heals=true){
            heal();
        }
        if(name.equalsIgnoreCase("Sir G")){
            if(noOfTurns==5){
            atk*=(0.20*baseATK);
        }//There will be if statements of similar structure for each enemy
        }
    }

    @Override
    public void displayInfo() {
        System.out.printf("Level %d - %s : %s \n %s \n %s", level, type, name, skillName, skillDesc);
    }

    @Override
    public void skill(Character opponent) {
       if(type.equalsIgnoreCase("Boss")){
           opponent.hp-=(0.15*opponent.hp);
       }else{
           opponent.hp-=(1.5*atk);
       }
    }
    
}
