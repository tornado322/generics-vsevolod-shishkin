package com.game.weapon;

public class Sword implements MeleeWeapon {
    @Override
    public int getDamage() {
        return 15;
    }

    @Override
    public String getName() {
        return "Sword";
    }
}
