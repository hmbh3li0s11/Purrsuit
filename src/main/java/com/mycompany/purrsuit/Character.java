/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public abstract class Character {

    protected String name, skillName, skillDesc;
    protected int baseATK, baseHP, baseDEF, noOfTurns, level, range;
    protected double atk, hp, def;

    //constructor
    public Character(String name, String skillName, String skillDesc, int baseATK, int baseHP, int baseDEF, int range) {
        this.name = name;
        this.skillName = skillName;
        this.skillDesc = skillDesc;
        this.baseATK = baseATK;
        this.atk = baseATK;
        this.baseHP = baseHP;
        this.hp = baseHP;
        this.baseDEF = baseDEF;
        this.def = baseDEF;
        this.noOfTurns = 0;
        this.range=range;
    }

    //getters
    public String getName() {
        return name;
    }
    public String getSkillName() {
        return skillName;
    }
    public String getSkillDesc() {
        return skillDesc;
    }
    public int getBaseATK() {
        return baseATK;
    }
    public int getBaseHP() {
        return baseHP;
    }
    public int getBaseDEF() {
        return baseDEF;
    }
    public int getNoOfTurns() {
        return noOfTurns;
    }
    public int getLevel() {
        return level;
    }
    public int getRange() {
        return range;
    }
    public double getAtk() {
        return atk;
    }
    public double getHp() {
        return hp;
    }
    public double getDef() {
        return def;
    }

    //other methods
    public void battle(Character character) {

    }

    public abstract void heal();

    public abstract void turnEffect();

    public abstract void skill();

    public abstract void displayInfo();

}
