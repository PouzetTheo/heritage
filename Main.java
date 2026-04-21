
import models.*;


class Main{

    static Fireball fireball = new Fireball(4);
    static Lightbolt lightbolt = new Lightbolt(2);

    public static void main(String[] args){
        Soldier rambo = new Soldier("sylvester", "stalone");
        Soldier swarzy = new Soldier("arnold", "swarzy");
        Mage leMage = new Mage("flavien", "formatteur");

        leMage.hurt(rambo);
        leMage.hurt(swarzy);
        swarzy.hurt(rambo);
        leMage.hurtWithSpell(fireball.getName(), swarzy);
        rambo.hurt(leMage);
    }
}