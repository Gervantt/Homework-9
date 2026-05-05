package com.narxoz.rpg.combatant;

import java.util.ArrayList;
import java.util.List;

/**
 * Hero is the Memento originator.
 * It owns the mutable state and is the only class that can
 * create or restore from a HeroMemento.
 */
public class Hero {

    private final String name;
    private int          hp;
    private int          mana;
    private int          gold;
    private List<String> inventory;

    public Hero(String name, int hp, int mana, int gold) {
        this.name      = name;
        this.hp        = hp;
        this.mana      = mana;
        this.gold      = gold;
        this.inventory = new ArrayList<>();
    }

    // ---- state mutators ----

    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    public void spendMana(int amount) {
        mana = Math.max(0, mana - amount);
    }

    public void spendGold(int amount) {
        gold = Math.max(0, gold - amount);
    }

    public void gainGold(int amount)  { gold += amount; }
    public void healHp(int amount)    { hp   += amount; }

    public void addItem(String item)    { inventory.add(item); }
    public void removeItem(String item) { inventory.remove(item); }

    // ---- Memento originator methods ----

    /** Creates a snapshot of the current mutable state. */
    public HeroMemento createMemento() {
        return new HeroMemento(hp, mana, gold, inventory);
    }

    /** Restores state from a previously saved snapshot. */
    public void restoreFromMemento(HeroMemento memento) {
        this.hp        = memento.getHp();
        this.mana      = memento.getMana();
        this.gold      = memento.getGold();
        this.inventory = memento.getInventory();
    }

    // ---- accessors ----

    public String       getName()      { return name; }
    public int          getHp()        { return hp; }
    public int          getMana()      { return mana; }
    public int          getGold()      { return gold; }
    public List<String> getInventory() { return List.copyOf(inventory); }

    public String stateSnapshot() {
        return String.format("%s [HP:%d  Mana:%d  Gold:%d  Items:%s]",
                name, hp, mana, gold, inventory);
    }
}
