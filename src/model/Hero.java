package model;

import java.util.Random;

public class Hero extends Entity {
    private int level;
    private int exp;
    private int gold;
    private boolean isRogue; // true - bandit, false - warrior
    
    public Hero(String name, int maxHP, int damage, int defense, boolean isRogue){
        super(name, maxHP, damage, defense);
        this.level = 1;
        this.exp = 0;
        this.gold = 0;
        this.isRogue = isRogue;
    }

    @Override
    public void attack(Entity target){
        if (isRogue){
            Random random = new Random();
            if(random.nextInt(100) > 25){
                System.out.println(this.name + "deals Critical damage!");
                target.takeDamage(this.damage * 2);
            }
            else super.attack(target);
        }
        else super.attack(target);
    }

    public void gainExp(int amount){
        this.exp += amount;
        if (exp >= 100){
            this.level++;
            this.exp -= 100;
            this.maxHp += 20;
            this.damage += 5;
            System.out.println("Level up!");
        }
    } 

    public void addGold(int amount){
        this.gold += amount;
        System.out.println("Received " + amount + " gold");
    }

    public int getLevel(){
        return this.level;
    }
    public int getExp(){
        return this.exp;
    }
    public int getGold(){
        return this.gold;
    }
}
