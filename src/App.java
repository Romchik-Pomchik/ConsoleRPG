import java.util.Scanner;
import model.Enemy;
import model.Hero;
import model.Item;
import service.BattleService;
import service.ShopService;
import java.util.Random;

public class App {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        BattleService battleService = new BattleService();
        ShopService shopService = new ShopService();

        System.out.println("\t\t\tWELCOE TO CONSOLE RPG");
        System.out.println("Enter your hero's name: ");
        String name = scanner.nextLine();

        System.out.println("Choose your class:");
        System.out.println("1. Warrior (120HP, 15 DMG, 5 DEF)");
        System.out.println("2. Rogue (85HP, 22 DMG, 2 DEF, 25% Crit)");
        System.out.println("Your choice: ");
        int classChoise = scanner.nextInt();

        Hero hero = switch (classChoise){
            case 2 -> new Hero(name, 85, 22, 2, true);
            default -> new Hero(name, 120, 15, 5, false);
        };

        while(true){
            System.out.println("\n\n\n VILLAGE HUB");
            System.out.println("1. Go to Dungeon (Battle)");
            System.out.println("2. Visit Merchant (Shop)");
            System.out.println("3. Character Stats and Inventory");
            System.out.println("4. Exit Game");

            int choice = scanner.nextInt();

            switch (choice){
                case 1 -> {
                    Enemy enemy = generateRandomEnemy(random);
                    battleService.startBattle(hero, enemy, scanner);
                }
                case 2 -> shopService.openShop(hero, scanner);
                case 3 -> printStats(hero);
                case 4 -> {
                    System.out.println("Thanks for playing. Goodbye)");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option");
            }

        }
    }

    private static Enemy generateRandomEnemy(Random random){
        return switch(random.nextInt(4)){
            case 0 -> new Enemy("Forest Wolf", 70, 16, 1, 55, 25);
            case 1 -> new Enemy("Goblin Scout", 55, 12, 2, 40, 20);
            case 2 -> new Enemy("Skeleton Warrior", 85, 18, 5, 75, 40);
            default -> new Enemy("Cave Troll", 130, 22, 3, 120, 65);
        };
    }

    private static void printStats(Hero hero){
        System.out.println("Level: " + hero.getLevel());
        System.out.println("EXP: " + hero.getExp() +"/100");
        System.out.println("Gold: " + hero.getGold());
        System.out.println("HP: " + hero.getHp() + "/" + hero.getMaxHP());
        System.out.println("DMG: " + hero.getDamage());
        System.out.println("Defense: " + hero.getDefense());

        if(hero.getEquippedArmor() != null){
            System.out.println("Armor: " + hero.getEquippedArmor().getItemName() + " DEF +" + hero.getEquippedArmor().getBonusValue());
        } else 
            System.out.println("Armor is not equipped");

        if(hero.getEquippedWeapon() != null){
            System.out.println("Weapon: " + hero.getEquippedWeapon().getItemName() + " DMG +" + hero.getEquippedWeapon().getBonusValue());
        } else 
            System.out.println("Weapon not equipped");

        if(hero.getInventory().isEmpty())
            System.out.println("Inventory is empty");
        else {
            System.out.println("Inventory: ");
            for (Item item : hero.getInventory()){
                System.out.println(item.getItemName());
            }
        }
    }
}