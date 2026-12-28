package service;

import java.util.Scanner;
import model.Hero;
import model.Enemy;

public class BattleService{
    public void startBattle(Hero hero, Enemy enemy, Scanner scanner){
        System.out.println("\t\t\tThe battle has begun: " + hero.getName() +" VS " + enemy.getName());

        while(hero.isAlive() && enemy.isAlive()){
            System.out.println("Your turn! Choose an action:");
            System.out.println("1.Attack");
            System.out.println("2.Drink Health Potion");

            int choice = scanner.nextInt();

            if(choice == 1){
                hero.attack(enemy);
            } else if(choice == 2){
                if(!hero.usePotion()) continue;
            } else {
                System.out.println("You got flustered and missed");
            }

            if(enemy.isAlive()){
                enemy.attack(hero);
            }
        }

        System.out.println("\t\t\tThe fight is over");

        if(hero.isAlive()){
            System.out.println("You defeated the " + enemy.getName());
            hero.gainExp(enemy.getExpReward());
            hero.addGold(enemy.getGoldReward());
        } else {
            System.out.println("You fellin battle...");
            hero.loseExp(enemy.getExpReward() * 3);
            hero.revive();
        }
    }
}
