package service;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import model.Hero;
import model.Item;
import model.ItemType;


public class ShopService {
    private List<Item> catalog = new ArrayList<>();

    public ShopService(){
        catalog.add(new Item("Small Potion",ItemType.POTION, 30, 15));
        catalog.add(new Item("Iron Sword", ItemType.WEAPON, 8, 40));
        catalog.add(new Item("Steel Sword", ItemType.WEAPON, 16, 90));
        catalog.add(new Item("Leather Armor", ItemType.ARMOR, 30, 4));
        catalog.add(new Item("Khight Plate", ItemType.ARMOR, 9, 85));
    }

    public void openShop(Hero hero, Scanner scanner){
        while(true){
            System.out.println("\n\n\nMERCHANT SHOP");
            System.out.println("Balance: "+ hero.getGold());

            for(int i = 0; i <= catalog.size(); i++){
                System.out.println((i + 1) + ". " + catalog.get(i));
            }
            System.out.println("0. Exit shop");

            int choice = scanner.nextInt();

            if(choice == 0){
                System.out.println("Leaving the shop...");
                break;
            } 
            if(choice < 1 || choice > catalog.size()){
                System.out.println("Invalid choice. Try again...");
                continue;
            }

            Item selectedItem = catalog.get(choice - 1);

            if(hero.spendGold(selectedItem.getPrice())){
                hero.addItem(selectedItem);
                if (selectedItem.getItemType() != ItemType.POTION){
                    hero.equipItem(selectedItem);
                }
            } else {
                System.out.println("Not enought gold");
            }

        }
    }

}
