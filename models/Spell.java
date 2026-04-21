package models;


abstract class Spell {
    private int damage;
    private String name = "unknow";

    // constructor
    public Spell(int damage){
        this.damage = damage;
    }

    public String getName(){
        return name;
    }

    protected void setName(String name){
        this.name = name;
    }


    public int getDamage() {
        return damage;
    }

}
