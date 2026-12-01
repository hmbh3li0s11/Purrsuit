/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

/**
 *
 * @author hannah, sabbie
 */
public class Accessories extends Item implements Usable{
    double incATK;
    double incHP;
    double incDEF;
    boolean equipped=false;
    
    //constructor
    public Accessories(String name, String description, double incATK, double incHP, double incDEF){
        super(name,description);
        this.incATK=incATK;
        this.incHP=incHP;
        this.incDEF=incDEF;
    }
    
    //getter
    public double getIncATK() {
        return incATK;
    }

    public double getIncHP() {
        return incHP;
    }

    public double getIncDEF() {
        return incDEF;
    }

    public boolean isEquipped() {
        return equipped;
    }

    //other methods
    @Override
    public void use(catCharacter catCharacter) {
        equipped=true;
        this.amount--;
        catCharacter.atk+=catCharacter.baseATK*incATK;
        catCharacter.hp+=catCharacter.baseHP*incHP;
        catCharacter.def+=catCharacter.baseDEF*incDEF;
    }
    public void unequip(catCharacter catCharacter){
        equipped=false;
        this.amount++;
        catCharacter.atk-=catCharacter.baseATK*incATK;
        catCharacter.hp-=catCharacter.baseHP*incHP;
        catCharacter.def-=catCharacter.baseDEF*incDEF;
    }
    
    
}
