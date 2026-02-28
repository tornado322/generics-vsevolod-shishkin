package com.game.weapon;

public class Bow implements RangeWeapon {
    @Override
    public int getDamage() {
        return 10;
    }

    @Override
    public String getName() {
        return "Bow";
    }
}
