import java.util.Scanner;
import model.Enemy;
import model.Hero;
import service.BattleService;

public class App {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);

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
        System.out.println("\nHero " + hero.getName() + " is ready for adventure!");

        Enemy goblin = new Enemy("Goblin Scout", 60, 14, 2, 100, 25);

        BattleService battleService = new BattleService();
        battleService.startBattle(hero, goblin, scanner);

        scanner.close();
    }
}
