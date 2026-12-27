package model;

public class Enemy extends Entity{
    private int expReward;
    private int goldReward;

    public Enemy(String name, int maxHp, int damage, int defense, int expReward, int goldReward){
        super(name, maxHp, damage, defense);
        this.expReward = expReward;
        this.goldReward = goldReward;
    }
    
    public int getExpReward(){
        return expReward;
    }
    public int getGoldReward(){
        return goldReward;
    }

}
