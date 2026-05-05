package com.narxoz.rpg.visitor;

import com.narxoz.rpg.artifact.*;

/**
 * Visitor 4 — OPEN/CLOSED PROOF.
 * Added without modifying any file inside artifact/.
 * Calculates total carry weight and flags items that exceed the party's weight limit.
 */
public class WeightCalculator implements ArtifactVisitor {

    private static final double SINGLE_ITEM_WARN_KG = 5.0;
    private double totalWeight = 0.0;

    private void weigh(Artifact a, double kg) {
        String warn = kg > SINGLE_ITEM_WARN_KG ? "  <- HEAVY" : "";
        System.out.printf("  [Weight] %-25s  %.2f kg%s%n", a.getName(), kg, warn);
        totalWeight += kg;
    }

    @Override public void visit(Weapon weapon) { weigh(weapon, weapon.getWeightKg()); }
    @Override public void visit(Potion potion) { weigh(potion, potion.getWeightKg()); }
    @Override public void visit(Scroll scroll) { weigh(scroll, scroll.getWeightKg()); }
    @Override public void visit(Ring ring)     { weigh(ring,   ring.getWeightKg());   }
    @Override public void visit(Armor armor)   { weigh(armor,  armor.getWeightKg());  }

    public double getTotalWeight() { return totalWeight; }
    public void   reset()          { totalWeight = 0.0; }
}
