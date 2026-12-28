package model;

public abstract class Entity{
    protected String name;
    protected int hp;
    protected int maxHp;
    protected int damage;
    protected int defense;

    public Entity(String name, int maxHp, int damage, int defense){
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.damage = damage;
        this.defense = defense;
    }

    public void attack(Entity target){
        System.out.println(this.name + " hits, " + target.getName() + " takes damage");
        target.takeDamage(this.damage);
    }

    public void takeDamage(int incomingDamage){
        int actualDamage = Math.max(1, incomingDamage - this.defense);
        this.hp = Math.max(0, this.hp - actualDamage); 
        System.out.println(this.name + " took " + actualDamage + " damage. (Remaining HP: " + this.hp + "/" + this.maxHp + ")");
    }

    public boolean isAlive(){
        return this.hp > 0;
    }

    public String getName(){
        return name;
    }
    public int getHp(){
        return hp;
    }
    public int getMaxHP(){
        return maxHp;
    }
    public int getDamage(){
        return damage;
    }
    public int getDefense(){
        return defense;
    }

}