package models;

import java.util.ArrayList;
public class Mage extends Character {
   private ArrayList<Spell> spells = new ArrayList<>();

    public Mage(String firstname, String lastname){
        super(firstname, lastname);
        this.setDamage(10);
        this.setHealth(20);
    }


    public ArrayList<Spell> getSpells(){
        return spells;
    }

    public void setSpell(Spell spell){
        spells.add(spell);
    }

    public void hurtWithSpell(String spellName, Character character){
        character.hurtBy(this, spellName);
        int charHealth = character.getHealth();
        int damages = this.getDamageOfSpell(spellName);
        character.setHealth(charHealth - damages );
    }

    private int getDamageOfSpell(String name){
        int damages = this.getDamage();
        for(Spell spell: spells){
            if(spell.getName().equals(name)){
                damages *= spell.getDamage();
            }
        }

        return damages;
    }


}
