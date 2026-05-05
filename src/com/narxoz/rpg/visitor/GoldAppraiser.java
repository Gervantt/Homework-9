package com.narxoz.rpg.visitor;

import com.narxoz.rpg.artifact.*;

/**
 * Visitor 1 — estimates the gold resale value of every artifact.
 * Weapons and armor are worth more than consumables.
 */
public class GoldAppraiser implements ArtifactVisitor {

    private int totalGold = 0;

    @Override
    public void visit(Weapon weapon) {
        int value = weapon.getDamage() * 10 + (weapon.isCursed() ? -50 : 0);
        value = Math.max(value, 5);
        System.out.printf("  [Gold] %-25s  =>  %d gp  (dmg %d%s)%n",
                weapon.getName(), value, weapon.getDamage(),
                weapon.isCursed() ? ", CURSED" : "");
        totalGold += value;
    }

    @Override
    public void visit(Potion potion) {
        int value = potion.getHealAmount() / 2 + (potion.isCursed() ? -20 : 0);
        value = Math.max(value, 1);
        System.out.printf("  [Gold] %-25s  =>  %d gp  (heals %d%s)%n",
                potion.getName(), value, potion.getHealAmount(),
                potion.isCursed() ? ", CURSED" : "");
        totalGold += value;
    }

    @Override
    public void visit(Scroll scroll) {
        int value = scroll.getManaCost() * 3 + (scroll.isCursed() ? -30 : 0);
        value = Math.max(value, 2);
        System.out.printf("  [Gold] %-25s  =>  %d gp  (spell: %s%s)%n",
                scroll.getName(), value, scroll.getSpellName(),
                scroll.isCursed() ? ", CURSED" : "");
        totalGold += value;
    }

    @Override
    public void visit(Ring ring) {
        int value = ring.getEnchantmentLevel() * 25 + (ring.isCursed() ? -40 : 0);
        value = Math.max(value, 5);
        System.out.printf("  [Gold] %-25s  =>  %d gp  (enchant +%d%s)%n",
                ring.getName(), value, ring.getEnchantmentLevel(),
                ring.isCursed() ? ", CURSED" : "");
        totalGold += value;
    }

    @Override
    public void visit(Armor armor) {
        int value = armor.getDefense() * 12 + (armor.isCursed() ? -60 : 0);
        value = Math.max(value, 5);
        System.out.printf("  [Gold] %-25s  =>  %d gp  (def %d%s)%n",
                armor.getName(), value, armor.getDefense(),
                armor.isCursed() ? ", CURSED" : "");
        totalGold += value;
    }

    public int getTotalGold() { return totalGold; }
    public void reset()       { totalGold = 0; }
}
