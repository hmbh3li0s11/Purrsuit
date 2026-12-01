/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public class Enemy extends Character{
    private String type;
    protected int affectionReward;
    public Enemy(String name, String type, String skillName, String skillDesc, int baseATK, int baseHP, int baseDEF, int range) {
        super(name, skillName, skillDesc, baseATK, baseHP, baseDEF, range);
        this.type=type;
        this.affectionReward=setAffectionReward();
    }
    
    //getter

    public String getType() {
        return type;
    }

    public int getAffectionReward() {
        return affectionReward;
    }
    
    //setter
    private int setAffectionReward() {
        if(type.equalsIgnoreCase("Boss")){
            return level+(9);
        }else if(type.equalsIgnoreCase("Elite")){
            return level+(4);
        }else if(type.equalsIgnoreCase("Normal")){
            return level+1;
        }return 0;
    }
    
    //other methods
    @Override
    public void heal() {
        if(this.type.equalsIgnoreCase("normal")){
            hp+=0.05*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(this.type.equalsIgnoreCase("elite")){
            hp+=0.10*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(this.type.equalsIgnoreCase("boss")){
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
        System.out.printf("Level %d - %s : %s \n %s \n %s", level, type, name, skillName, skillDesc);
    }
    
}
