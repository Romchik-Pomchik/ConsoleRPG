package model;

import java.util.Random;
import java.util.List;
import java.util.ArrayList;


public class Hero extends Entity {
    private int level;
    private int exp;
    private int gold;
    private boolean isRogue; // true - rogue, false - warrior
    private List<Item> inventory = new ArrayList<>();
    private Item equippedWeapon;
    private Item equippedArmor;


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

    public void revive(){
        this.hp = maxHp/4;
        System.out.println("Some wandered dragged you to the village\n" + "You wakes up (HP: " + this.hp +"/" + this.maxHp + ")");
    }

    public void addGold(int amount){
        this.gold += amount;
        System.out.println("Received " + amount + " gold");
    }

    public void addItem(Item item){
        this.inventory.add(item);
        System.out.println("Item added to inventory: " + item.getItemName());
    }

    public boolean spendGold(int amount){
        if (this.gold >= amount){
            this.gold -= amount;
            return true;
        }
        return false;
    }

    public void equipItem(Item item){
        if (item.getItemType() == ItemType.WEAPON){
            if(equippedWeapon != null){
                damage -= equippedWeapon.getBonusValue();
            }
            equippedWeapon = item;
            damage += equippedWeapon.getBonusValue();
            System.out.println("Weapon " + item.getItemName() + "equipped");    
        } else if (item.getItemType() == ItemType.ARMOR){
            if(equippedArmor != null){
                defense -= equippedArmor.getBonusValue();
            }
            equippedArmor = item;
            defense += equippedArmor.getBonusValue();
            System.out.println("Armor " + equippedArmor.getItemName() + " equipped");
        }
        else {
            System.out.println("You cannot equip a potion!");
        }
    }

    public void heal(int amount){
        int oldHp = this.hp;
        this.hp = Math.max(this.maxHp, this.hp + amount);
        int healed = this.hp - oldHp;
        System.out.println(this.name + " restored " + healed +"HP. (HP: " + this.hp + "/" + this.maxHp + ")");
    }

    public boolean usePotion(){
        for(Item item : this.inventory){
            if(item.getItemType() == ItemType.POTION){
                heal(item.getBonusValue());
                this.inventory.remove(item);
                return true;
            }
        }
        System.out.println("No potions left in your inentory!");
        return false;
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
    public List<Item> getInventory(){
        return inventory;
    }
    public Item getEquippedWeapon(){
        return equippedWeapon;
    }
    public Item getEquippedArmor(){
        return equippedArmor;
    }
}
