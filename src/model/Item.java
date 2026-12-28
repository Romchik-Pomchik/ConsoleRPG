package model;

public class Item {
    private String name;
    private ItemType type;
    private int bonusValue;
    private int price;

    public Item(String name, ItemType type, int bonusValue, int price){
        this.name = name;
        this.type = type;
        this.bonusValue = bonusValue;
        this.price = price;
    }

    public String getItemName(){
        return name;
    }
    public ItemType getItemType(){
        return type;
    }
    public int getBonusValue(){
        return bonusValue;
    }
    public int getPrice(){
        return price;
    }

    @Override
    public String toString(){
        String bonusLabel = switch (this.type){
            case WEAPON -> "+" + this.bonusValue + " DMG";
            case ARMOR -> "+" + this.bonusValue + " DEF";
            case POTION -> "+" + this.bonusValue + " HP";
        };
        return this.name + " [" + this.type + ", " + bonusLabel + "] - " + this.price + "gold";
    }
}
