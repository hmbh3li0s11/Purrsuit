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
    public void use(Player player,catCharacter catCharacter){
        if(catCharacter.accessorySlots.length<3){
        equipped=true;
        amount--;
        player.removeUnobtainedItems();
        catCharacter.atk+=catCharacter.baseATK*incATK;
        catCharacter.hp+=catCharacter.baseHP*incHP;
        catCharacter.def+=catCharacter.baseDEF*incDEF;
        }else{
            System.out.println("Accessory Slots Full! (max: 3)");
        }
    }
    public void unequip(Player player, catCharacter catCharacter)throws noAccessoryException{
        if(catCharacter.accessorySlots.length<=0){
            throw new noAccessoryException(catCharacter.getName() + "doesn't have any accessories!");
        }else{
        equipped=false;
        amount++;
        player.obtainItem(this);
        catCharacter.atk-=catCharacter.baseATK*incATK;
        catCharacter.hp-=catCharacter.baseHP*incHP;
        catCharacter.def-=catCharacter.baseDEF*incDEF;
        }
    }
    
    
}
