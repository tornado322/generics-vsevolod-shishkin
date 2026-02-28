import com.game.GameSolution;
import com.game.hero.Archer;
import com.game.hero.Hero;
import com.game.hero.Mage;
import com.game.hero.Warrior;
import com.game.weapon.Bow;
import com.game.weapon.Sword;
import com.game.weapon.Wand;
import com.game.weapon.Weapon;
import com.pairs.PairRunner;

public class Main {
    public static void main(String[] args) {
        PairRunner.runTest();

        Hero<Bow> hero1 = new Archer();
        hero1.setWeapon(new Bow());

        Hero<Sword> hero2 = new Warrior();
        hero2.setWeapon(new Sword());

        Hero<Wand> hero3 = new Mage();
        hero3.setWeapon(new Wand());

        GameSolution.printHeroInfo(hero1);
        GameSolution.printHeroInfo(hero2);
        GameSolution.printHeroInfo(hero3);

        Hero<Weapon> hero = new Hero<>() {}; // наверное так? по заданию вроде бы так....
        GameSolution.equipHero(hero);
    }
}
