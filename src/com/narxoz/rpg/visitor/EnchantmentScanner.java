package com.narxoz.rpg.visitor;

import com.narxoz.rpg.artifact.*;

/**
 * Visitor 2 — scans and narrates the magical properties of each artifact.
 * Treats weapons, scrolls, and rings with dedicated magical commentary.
 */
public class EnchantmentScanner implements ArtifactVisitor {

    @Override
    public void visit(Weapon weapon) {
        String aura = weapon.getDamage() >= 30 ? "POWERFUL" :
                      weapon.getDamage() >= 15 ? "moderate" : "faint";
        System.out.printf("  [Enchant] %-25s  Aura: %-8s  Damage: %d%s%n",
                weapon.getName(), aura, weapon.getDamage(),
                weapon.isCursed() ? "  *** DARK ENERGY DETECTED ***" : "");
    }

    @Override
    public void visit(Potion potion) {
        String type = potion.isCursed() ? "POISON FLASK" : "healing brew";
        System.out.printf("  [Enchant] %-25s  Type: %-14s  Potency: %d HP%n",
                potion.getName(), type, potion.getHealAmount());
    }

    @Override
    public void visit(Scroll scroll) {
        String complexity = scroll.getManaCost() >= 40 ? "arcane" :
                            scroll.getManaCost() >= 20 ? "adept"  : "novice";
        System.out.printf("  [Enchant] %-25s  Spell: %-16s  Complexity: %-7s  Cost: %d mana%s%n",
                scroll.getName(), scroll.getSpellName(), complexity, scroll.getManaCost(),
                scroll.isCursed() ? "  *** TRAP GLYPH ***" : "");
    }

    @Override
    public void visit(Ring ring) {
        String tier = ring.getEnchantmentLevel() >= 4 ? "LEGENDARY" :
                      ring.getEnchantmentLevel() >= 2 ? "rare"      : "common";
        System.out.printf("  [Enchant] %-25s  Tier: %-9s  Enchant: +%d%s%n",
                ring.getName(), tier, ring.getEnchantmentLevel(),
                ring.isCursed() ? "  *** BOUND CURSE ***" : "");
    }

    @Override
    public void visit(Armor armor) {
        String grade = armor.getDefense() >= 20 ? "MASTERWORK" :
                       armor.getDefense() >= 10 ? "forged"     : "crude";
        System.out.printf("  [Enchant] %-25s  Grade: %-10s  Defense: %d%s%n",
                armor.getName(), grade, armor.getDefense(),
                armor.isCursed() ? "  *** HEXED PLATE ***" : "");
    }
}
