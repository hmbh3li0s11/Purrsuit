/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.purrsuit;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author hannah, sabbie
 */
public class catCharacter extends Character{
    protected String catBreed,catPersonality,catLikes,catDislikes, evolution;
    protected int affection,hunger;
    private int maxAffection, skillCooldown, currentCooldown;
    private static int maxHunger;
    protected Accessories[] accessorySlots;
    private static ArrayList<catCharacter> catList = new ArrayList<>();
    
    //constructor
    public catCharacter(String name, String skillName, String skillDesc, int baseATK, int baseHP, int baseDEF, String catBreed, String catPersonality, String catLikes, String catDislikes, int skillCooldown) {
        super(null, skillName, skillDesc, baseATK, baseHP, baseDEF);
        this.catBreed=catBreed;
        this.catPersonality=catPersonality;
        this.catLikes=catLikes;
        this.catDislikes=catDislikes;
        this.evolution="Base";
        this.accessorySlots= new Accessories[3];
        this.skillCooldown=skillCooldown;
        this.currentCooldown=0;
        catList.add(this);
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
    
    //setters
    public void setName(String name){
        this.name=name;
    } 
    //other methods
    @Override
    public void heal() {
        if(evolution.equalsIgnoreCase("base")){
            hp+=0.05*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(evolution.equalsIgnoreCase("advanced")){
            hp+=0.10*baseHP;
            System.out.printf("%s has healed!",name);
        }else if(evolution.equalsIgnoreCase("extraAdvanced")){
            hp+=0.15*baseHP;
            System.out.printf("%s has healed!",name);
        }
    }
    @Override
    public void turnEffect() {
        if(catBreed.equalsIgnoreCase("Orange Tabby")){
            if(noOfTurns%2==0){
                hp+=(0.3*baseHP);
            }
        }//There will be if statements of similar structure for each breed
    }
    @Override
    public void skill(Character opponent) {
        if(currentCooldown==0){
        System.out.println("Use Skill? (Yes/No)");
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
            if(input.equalsIgnoreCase("Yes")){
                if(catBreed.equalsIgnoreCase("Orange Tabby")){
                opponent.hp-=(0.3*hp);
        }//There will be if statements of similar structure for each breed
            currentCooldown=skillCooldown;
        }
        }else{
           currentCooldown--;
           System.out.println("Skill in Cooldown");
        }
    }
    @Override
    public void displayInfo() {
        System.out.printf("Name: %s \n Breed %s \n Personality: %s \n Likes: %s \n Dislikes: %s \n  Current Evolution: %s \n ", name, catBreed, catPersonality, catLikes, catDislikes, evolution);
    }
    public void evolve(){
        while(!(evolution.equalsIgnoreCase("Ascendant"))){
           if(level%50==0 && evolution.equalsIgnoreCase("Base")){
               evolution="Advanced";
               baseATK*=0.5;
               baseHP*=0.5;
               baseDEF*=0.5;
           }else if(level%50==0 && evolution.equalsIgnoreCase("Advanced")){
               evolution="Acendant";
               baseATK*=0.5;
               baseHP*=0.5;
               baseDEF*=0.5;
           }
       }
    }
    public void encouragementPlease(){
        if(catPersonality.equalsIgnoreCase("Kind & Sociable")){
            System.out.printf("%s roots for you! They loaf, blink slowly, and purr while you work", name);
        }else if(catPersonality.equalsIgnoreCase("Clingy")){
            System.out.printf("%s watches you work, will sit on your lap after a while", name);
        }else if(catPersonality.equalsIgnoreCase("Nonchalant")){
            System.out.printf("%s stares at you, they ain’t mad tho.", name);
        }else if(catPersonality.equalsIgnoreCase("Spicy")){
            System.out.printf("%s hisses/gives a warning look at you.", name);
        }
    }
    public void levelUp(Enemy enemy){
        int max=100;
        while(level<max){
            if(affection==maxAffection){
                affection=0;
                maxAffection*=2;
                level++;
                enemy.level+=5;
            }
        }
    }
    private void battle(Enemy enemy, Player player) {
        boolean catWins=false;
        while(enemy.getHp()!= 0 && this.hp!=0){
            this.attack(enemy);
            enemy.attack(this);
            if(enemy.getHp()<=0){
                System.out.printf("%s defeated %s", this.name, enemy.getName());
                catWins=true;
            }else if(this.hp<=0){
                System.out.printf("%s defeated %s", enemy.getName(), this.name);
                catWins=false;
            }
        }
        if(catWins==true){
            if(enemy.getType().equalsIgnoreCase("boss")){
                affection+=enemy.affectionReward;
                player.obtainItem(enemy.chest);
            }else{
                affection+=enemy.affectionReward;
            }
        }
    }
    public void enterStage(Stage stage, Player player){
        stage.warning(this);
        System.out.printf("\n Do you want to enter %s? \n (Yes/No)", stage.getName());
        String input;
        Scanner scan = new Scanner(System.in);
        input=scan.nextLine();
        if(input.equalsIgnoreCase("Yes")){
            for(Enemy enemy:stage.enemies){
                this.battle(enemy, player);
            }
        }else{
            System.out.printf("\n You have left %s.", stage.getName());
        }
    }
    public static catCharacter selectCat(String name){
        boolean found = false;
        for(catCharacter cat : catList){
            if(cat.getName().equalsIgnoreCase(name)){
                found = true;
                return cat;
            }
        }
        if(!found){
            System.out.printf("%s not found!", name);
        }
        return null;
    }
}
