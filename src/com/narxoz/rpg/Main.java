package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.vault.ChronomancerEngine;
import com.narxoz.rpg.vault.VaultRunResult;

import java.io.PrintStream;
import java.util.List;

/**
 * Entry point for Homework 9 — Chronomancer's Vault.
 *
 * Creates two differently configured heroes, runs the vault demo,
 * and prints the final VaultRunResult.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        // ── Two heroes with different starting states ─────────────────
        Hero warrior = new Hero("Kael (Warrior)", 120, 40, 350);
        warrior.addItem("Silver Talisman");
        warrior.addItem("Rations x3");

        Hero mage = new Hero("Lyra (Mage)", 70, 150, 500);
        mage.addItem("Spellbook");
        mage.addItem("Mana Crystal");
        mage.addItem("Teleport Stone");

        // ── Run the vault ─────────────────────────────────────────────
        ChronomancerEngine engine = new ChronomancerEngine();
        VaultRunResult result = engine.runVault(List.of(warrior, mage));

        // ── Print the summary ─────────────────────────────────────────
        System.out.println(result);
    }
}
