package models;


abstract class Character {
    
    private String firstname;
    private String lastname;
    private int damage = 10;
    private int health = 10;
    private boolean isDead = false;
    

    protected Character(String firstname, String lastname){
        this.firstname = firstname;
        this.lastname = lastname;
    }



    public String getFirstname(){
        return firstname;
    }

    public String getLastname(){
        return lastname;
    }

    protected int getDamage(){
        return damage;
    }

    protected void setDamage(int damage){        
        this.damage = damage;
    }

    protected void setHealth(int health){
        this.health = health;
        if(this.health <= 0){
            setIsDead();
            System.out.printf("%s %s est mort \n", getFirstname(), getLastname());
            this.health = 0;
        }else{
            System.out.printf("%s %s health: %d\n", getFirstname(), getLastname(), getHealth());
        }
    }

    protected int getHealth(){
        return health;
    }

    protected void setIsDead(){
        isDead = true;
    }

    protected boolean getIseDead(){
        return isDead;
    }

    
    public void hurt(Character character){

        if(isDead){
            System.out.printf("%s %s ne peut pas attaquer car il est mort\n", getFirstname(), getLastname());
        }else if(character.getIseDead()){
            System.out.printf(
                "%s %s est déjà mort\n",
                character.getFirstname(),
                character.getLastname()
            );
        }else{
            character.hurtBy(this);
            character.setHealth(character.health - damage);
        }
    }

    // ataque simple
    protected void hurtBy(Character attaquant){
        System.out.printf(
            "%s %s est attaqué par %s %s\n",
            getFirstname(),
            getLastname(),
            attaquant.getFirstname(),
            attaquant.getLastname()
        );
    }

    // attaque avec un sort
    protected void hurtBy(Character attaquant, String spellName){
        System.out.printf(
            "%s %s est attaqué par %s %s avec un %s\n",
            getFirstname(),
            getLastname(),
            attaquant.getFirstname(),
            attaquant.getLastname(),
            spellName
        );
    }

    
}
