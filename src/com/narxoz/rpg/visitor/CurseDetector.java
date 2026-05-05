package com.narxoz.rpg.visitor;

import com.narxoz.rpg.artifact.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Visitor 3 — detects and catalogues cursed artifacts.
 * Safe items receive a brief clearance note; cursed items get a prominent warning.
 */
public class CurseDetector implements ArtifactVisitor {

    private final List<String> cursedItems = new ArrayList<>();

    private void flag(Artifact a, boolean cursed, String detail) {
        if (cursed) {
            String msg = String.format("  [CURSE] *** %-25s — %s ***", a.getName(), detail);
            System.out.println(msg);
            cursedItems.add(a.getName());
        } else {
            System.out.printf("  [Curse] %-25s  CLEAR%n", a.getName());
        }
    }

    @Override
    public void visit(Weapon weapon) {
        flag(weapon, weapon.isCursed(),
             "blade harbours a blood-thirst hex, -50 gp penalty");
    }

    @Override
    public void visit(Potion potion) {
        flag(potion, potion.isCursed(),
             "liquid is inverted — drains HP instead of restoring it");
    }

    @Override
    public void visit(Scroll scroll) {
        flag(scroll, scroll.isCursed(),
             "trap glyph will backfire on the caster");
    }

    @Override
    public void visit(Ring ring) {
        flag(ring, ring.isCursed(),
             "bound curse — cannot be removed once equipped");
    }

    @Override
    public void visit(Armor armor) {
        flag(armor, armor.isCursed(),
             "hexed plate drains 1 HP/min while worn");
    }

    public List<String> getCursedItemNames() {
        return List.copyOf(cursedItems);
    }

    public int getCursedCount() { return cursedItems.size(); }
    public void reset()         { cursedItems.clear(); }
}
