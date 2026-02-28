package com.game;

import com.game.hero.Hero;
import com.game.weapon.Sword;
import com.game.weapon.Weapon;

public class GameSolution {
    public static void printHeroInfo(Hero<? extends Weapon> hero) {
        String[] weaponClassInfoArray = hero.getWeapon().getClass().toString().split("\\.");
        String[] heroClassInfoArray = hero.getClass().toString().split("\\.");
        System.out.println("Герой: " + heroClassInfoArray[weaponClassInfoArray.length - 1]);
        System.out.println("Оружие: " + weaponClassInfoArray[weaponClassInfoArray.length - 1]);
        System.out.println("Урон оружия: " + hero.getWeapon().getDamage());
    }

    // наверное так... сигнатура 1 в 1 из задания
    public static void equipHero(Hero<? super Weapon> hero) {
        hero.setWeapon(new Sword());
    }
}
