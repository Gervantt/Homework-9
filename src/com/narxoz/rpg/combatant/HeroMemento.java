package com.narxoz.rpg.combatant;

import java.util.ArrayList;
import java.util.List;

/**
 * Immutable snapshot of a Hero's mutable state.
 *
 * Getters are package-private — Hero (same package) can restore from them,
 * but Caretaker (different package) cannot inspect the saved state.
 * This is the memento boundary enforced by the compiler.
 */
public final class HeroMemento {

    private final int          hp;
    private final int          mana;
    private final int          gold;
    private final List<String> inventory;   // defensive copy of item names

    HeroMemento(int hp, int mana, int gold, List<String> inventory) {
        this.hp        = hp;
        this.mana      = mana;
        this.gold      = gold;
        this.inventory = List.copyOf(inventory);   // immutable snapshot
    }

    // ---- package-private accessors (Hero can see these; Caretaker cannot) ----

    int          getHp()        { return hp; }
    int          getMana()      { return mana; }
    int          getGold()      { return gold; }
    List<String> getInventory() { return new ArrayList<>(inventory); }
}
