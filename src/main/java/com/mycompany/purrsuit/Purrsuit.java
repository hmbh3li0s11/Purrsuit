/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.purrsuit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
/**
 *
 * @author hannah, sabbie
 */

//Please note that there aren't any exceptions right now.
public class Purrsuit {
    public static void main(String[] args) {
        Player player= new Player();
        catCharacter orangeTabby=new catCharacter(null, "Tabby Love", "Deals damage equal to 30% of current HP.", 10, 20, 10, "Orange Tabby", "Kind & Sociable", "Chicken", "Beef", 2);
        TreasureChest blobChest=new TreasureChest("THE BLOB chest","Must I say anythings else?", "Gold");
        Enemy sirG = new Enemy("Sir G", "Boss", "MATH BUFF", "Every 5 turns, increases ATK by 20% of base ATK. Every turn, deals 150% of ATK", 5, 20, 5, blobChest, false);
        Food chicken = new Food("Chicken","Juicylicious", "medium", "Spicy");
        Accessories pinkCollar = new Accessories("Pink Collar", "But sir, she's a material girl!", 0.1, 0.2, 0);
        player.inventory.add(chicken);
        player.inventory.add(pinkCollar);
        ArrayList<Stage> stages = new ArrayList<>();
        Stage blob = new Stage("BLOB", 1);
        stages.add(blob);
        blob.enemies.add(sirG);
 
        
        
        String input = "";
        Scanner scan = new Scanner(System.in);
        System.out.println("PURRSUIT \n by: Hannah and Sabbie :)");
        
        System.out.println("Make your character!\n Choose name:");
        input=scan.nextLine();
        player.setName(input);
        input="";
        
        System.out.println("Type: (Female, Male, Other)");
        input=scan.nextLine();
        player.setType(input);
        input="";
        
        System.out.println("Choose a cat!: \n Orange Tabby");
        catCharacter selectedCat;
        input=scan.nextLine();
        selectedCat=catCharacter.selectCat(input);
        player.setChosenCat(selectedCat);
        input="";
        
        System.out.println("Name your new Cat!");
        input=scan.nextLine();
        selectedCat.setName(input);
        input="";
        
        int noInput=Integer.parseInt(input);
        while(noInput!=4){
        System.out.println("(What to do (Enter Number)? \n 1. Pet Cat \n 2. Check Inventory \n 3. Check Dreamscapes \n 4. Exit");
        noInput=scan.nextInt();
        
        switch(noInput){
            case 1:
                player.petCat(player.chosenCat);
            break;
            
            case 2:
                player.inventory.sort(Comparator.comparing(Item::getName));
                for(Item item : player.inventory){
                System.out.printf("Name: %s \n Description: %s \n Amount: %d \n \n", item.getName(), item.getDescription(), item.getAmount());
                }
                System.out.println("Do you want to use an Item? (Yes or No)");
                input=scan.nextLine();
                if(input.equalsIgnoreCase("Yes")){
                    Item chosenItem;
                    input="";
                    System.out.println("Please Enter Item name");
                    input=scan.nextLine();
                    chosenItem=player.selectItem(input);
                    chosenItem.use(player,player.chosenCat);
                    input="";
                }
            break;
            case 3:
                System.out.println("Your cat is having a dream... \n (Choose a dreamscape (name) to enter)");
                for (Stage stage : stages) {
                    System.out.printf("%s \n Recommended Level: %d", stage.getName(), stage.getRecommendedCharacterLevel());
                }
                System.out.println("Enter a Dreamscape? (Yes/No");
                input=scan.nextLine();
                if(input.equalsIgnoreCase("Yes")){
                boolean found=false;
                Stage chosenStage = null;
                for(Stage stage : stages){
                if(stage.getName().equalsIgnoreCase(input)){
                found=true;
                chosenStage=stage;
                }
                }
                if(!found){
                    System.out.printf("%s not found!", input);
                }else{
                    player.chosenCat.enterStage(chosenStage, player);
                }
                }
            break;
            default:
                System.out.println("Input not recognized");
        }
}
}
}

