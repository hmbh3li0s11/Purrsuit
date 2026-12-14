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
public class TreasureChest extends Item implements Usable, AffectionSource{
    private ArrayList<Item> itemTreasures;
    private String chestRank;
    private int affectionReward;
    public TreasureChest(String name, String description, String chestRank) {
        super(name, description);
        this.chestRank=chestRank;
        this.affectionReward=setAffectionReward();
    }

    @Override
    public void use(Player player, catCharacter catCharacter) {
        for(Item item:itemTreasures){
            player.obtainItem(item);
        }
        catCharacter.affection+=affectionReward;
    }

    @Override
    public final int setAffectionReward() {
        if(chestRank.equalsIgnoreCase("Wood")){
            return 15;
        }else if(chestRank.equalsIgnoreCase("Silver")){
            return 15*2;
        }else if(chestRank.equalsIgnoreCase("Gold")){
            return 15*3;
        }return 0;
    }
    
}
