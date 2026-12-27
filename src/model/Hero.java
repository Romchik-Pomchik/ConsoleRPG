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
        if (this.isRogue && new Random().nextInt(100) < 25){
                System.out.println("CRITICAL DAMAGE! " + this.name + " finds a vulnerable spot on the " + target.getName() + "!");
                target.takeDamage(this.damage * 2);
        } else {
            super.attack(target);
        }
    }

    public void gainExp(int amount){
        this.exp += amount;
        System.out.println("Experienced gained: " + amount + ". (Current experience: " + this.exp + "/100)");

        while (this.exp >= 100){
            this.level++;
            this.exp -= 100;
            this.maxHp += 20;
            this.damage += 5;
            //this.hp = this.maxHp;
            System.out.println("Level up! Stats increased!");
        }
    } 

    public void loseExp(int amount){
        this.exp -= amount;
        System.out.println("You lost " + amount + "experience");

        while(this.exp < 0){
            if(this.level > 1){
                this.level--;
                this.exp += 100;
                this.maxHp -= 20;
                this.damage -= 5;
                System.out.println("Level lowered, you loser");
            } else {
                this.exp = 0;
                break;
            }
        }
        System.out.println("Current level: " + this.level + ". ( Experience: " + this.exp + "/100)");
    }

    public void addGold(int amount){
        this.gold += amount;
        System.out.println("Received " + amount + " gold");
    }

    public int getLevel(){
        return level;
    }
    public int getExp(){
        return exp;
    }
    public int getGold(){
        return gold;
    }
}
