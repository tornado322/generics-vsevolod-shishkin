package com.game.hero;

import com.game.weapon.Weapon;

public abstract class Hero<T extends Weapon> {
    private T weapon;

    public T getWeapon() {
        return this.weapon;
    }

    public void setWeapon(T weapon) {
        this.weapon = weapon;
    }

    //public abstract String getName();
}
