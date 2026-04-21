package models;

public class Soldier extends Character {
    
    public Soldier(String firstname, String lastname){
        super(firstname, lastname);
        this.setDamage(10);
        this.setHealth(20);
    }
}
