package com.narxoz.rpg.vault;

import com.narxoz.rpg.artifact.*;
import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.HeroMemento;
import com.narxoz.rpg.memento.Caretaker;
import com.narxoz.rpg.visitor.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Orchestrates a full Chronomancer's Vault run:
 *  1. Builds the mixed artifact inventory
 *  2. Runs 3 concrete visitors through Inventory.accept(visitor)
 *  3. Saves hero snapshots before vault events
 *  4. Triggers state-changing traps
 *  5. Restores heroes from saved mementos
 *  6. Runs the 4th visitor (open/closed proof)
 *  7. Returns a VaultRunResult
 */
public class ChronomancerEngine {

    private static final String DIV = "─".repeat(55);

    /** Builds a shared inventory of 7 artifacts for the demo. */
    public static Inventory buildInventory() {
        Inventory inv = new Inventory();
        inv.add(new Weapon("Blade of Dusk",       "Ancient cursed blade",       35, true,  3.2));
        inv.add(new Weapon("Silver Longsword",     "Blessed by the moon temple", 22, false, 2.8));
        inv.add(new Potion("Elixir of Vitality",  "Restores HP",                60, false, 0.4));
        inv.add(new Potion("Vial of Nightshade",  "Cursed poison draught",      15, true,  0.3));
        inv.add(new Scroll("Scroll of Fireball",  "High-dmg fire spell",        "Fireball",    45, false, 0.1));
        inv.add(new Scroll("Scroll of Doom",      "Dangerous forbidden spell",  "Doom Pulse",  30, true,  0.1));
        inv.add(new Ring(  "Ring of the Abyss",   "Enchanted ring, cursed",      3, true,  0.05));
        inv.add(new Ring(  "Ring of Clarity",     "Boosts mana regeneration",    5, false, 0.04));
        inv.add(new Armor( "Stormplate Cuirass",  "Masterwork chest armour",    24, false, 8.5));
        inv.add(new Armor( "Hexed Mail Shirt",    "Cursed chainmail",           12, true,  6.0));
        return inv;
    }

    /**
     * Runs the full vault sequence for two heroes.
     *
     * @param heroes list containing at least 2 heroes
     * @return VaultRunResult summarising the run
     */
    public VaultRunResult runVault(List<Hero> heroes) {

        // ── Caretakers (one per hero) ──────────────────────────────────
        List<Caretaker> caretakers = new ArrayList<>();
        for (Hero ignored : heroes) caretakers.add(new Caretaker());

        int snapshotsTaken  = 0;
        int rewindsPerformed = 0;

        // ── Build inventory ────────────────────────────────────────────
        Inventory vault = buildInventory();
        banner("THE CHRONOMANCER'S VAULT");
        System.out.printf("  Vault contains %d artifacts.%n%n", vault.size());

        // ══════════════════════════════════════════════════════════════
        // PHASE 1: APPRAISAL — apply 3 visitors via Inventory.accept()
        // ══════════════════════════════════════════════════════════════

        GoldAppraiser   goldAppraiser   = new GoldAppraiser();
        EnchantmentScanner enchantScanner = new EnchantmentScanner();
        CurseDetector   curseDetector   = new CurseDetector();

        section("VISITOR 1 — GOLD APPRAISAL");
        vault.accept(goldAppraiser);
        System.out.printf("%n  Total inventory value: %d gp%n", goldAppraiser.getTotalGold());

        section("VISITOR 2 — ENCHANTMENT SCANNER");
        vault.accept(enchantScanner);

        section("VISITOR 3 — CURSE DETECTOR");
        vault.accept(curseDetector);
        System.out.printf("%n  %d cursed item(s) flagged: %s%n",
                curseDetector.getCursedCount(), curseDetector.getCursedItemNames());

        // ══════════════════════════════════════════════════════════════
        // PHASE 2: MEMENTO — snapshot heroes before the trap
        // ══════════════════════════════════════════════════════════════

        section("MEMENTO PHASE — SAVING HERO STATES");
        for (int i = 0; i < heroes.size(); i++) {
            Hero hero = heroes.get(i);
            System.out.println("  BEFORE trap: " + hero.stateSnapshot());
            HeroMemento snap = hero.createMemento();
            caretakers.get(i).save(snap);
            snapshotsTaken++;
            System.out.printf("  Snapshot saved for %s  (caretaker holds %d snapshot(s))%n%n",
                    hero.getName(), caretakers.get(i).size());
        }

        // ══════════════════════════════════════════════════════════════
        // PHASE 3: VAULT TRAP — state changes
        // ══════════════════════════════════════════════════════════════

        section("VAULT EVENT — CHRONO TRAP TRIGGERED");
        Hero hero1 = heroes.get(0);
        Hero hero2 = heroes.get(1);

        System.out.println("  A time-rift trap erupts!");
        hero1.takeDamage(40);
        hero1.spendMana(25);
        hero1.spendGold(100);
        hero1.removeItem("Silver Talisman");
        hero1.addItem("Cursed Brand");
        System.out.println("  " + hero1.getName() + " hit by Doom Pulse — state after trap:");
        System.out.println("    " + hero1.stateSnapshot());

        System.out.println();
        System.out.println("  A cursed ring drains the mage's mana!");
        hero2.spendMana(50);
        hero2.spendGold(200);
        hero2.takeDamage(20);
        System.out.println("  " + hero2.getName() + " drained by Ring of the Abyss — state after trap:");
        System.out.println("    " + hero2.stateSnapshot());

        // ══════════════════════════════════════════════════════════════
        // PHASE 4: REWIND — restore from mementos
        // ══════════════════════════════════════════════════════════════

        section("MEMENTO PHASE — REWINDING HERO STATES");
        System.out.println("  The Chronomancer activates the time crystals...");
        System.out.println();
        for (int i = 0; i < heroes.size(); i++) {
            Hero hero = heroes.get(i);
            HeroMemento saved = caretakers.get(i).undo();
            hero.restoreFromMemento(saved);
            rewindsPerformed++;
            System.out.printf("  AFTER rewind: %s%n%n", hero.stateSnapshot());
        }

        // ══════════════════════════════════════════════════════════════
        // PHASE 5: OPEN/CLOSED PROOF — 4th visitor, no artifact edits
        // ══════════════════════════════════════════════════════════════

        WeightCalculator weightCalc = new WeightCalculator();
        section("VISITOR 4 — WEIGHT CALCULATOR (open/closed proof)");
        System.out.println("  Added without modifying any file in artifact/");
        System.out.println();
        vault.accept(weightCalc);
        System.out.printf("%n  Total carry weight: %.2f kg%n", weightCalc.getTotalWeight());

        // ══════════════════════════════════════════════════════════════
        // BUILD RESULT
        // ══════════════════════════════════════════════════════════════
        List<String> finalStates = new ArrayList<>();
        for (Hero h : heroes) finalStates.add(h.stateSnapshot());

        return new VaultRunResult(
                goldAppraiser.getTotalGold(),
                curseDetector.getCursedCount(),
                weightCalc.getTotalWeight(),
                snapshotsTaken,
                rewindsPerformed,
                finalStates
        );
    }

    // ── pretty-print helpers ──────────────────────────────────────────

    private static void banner(String title) {
        System.out.println("\n" + "═".repeat(55));
        System.out.println("  " + title);
        System.out.println("═".repeat(55));
    }

    private static void section(String title) {
        System.out.println("\n" + DIV);
        System.out.println("  " + title);
        System.out.println(DIV);
    }
}
