package com.narxoz.rpg.vault;

import java.util.List;

/**
 * Immutable summary of a single Chronomancer's Vault run.
 */
public final class VaultRunResult {

    private final int    totalGoldAppraised;
    private final int    cursedItemsFound;
    private final double totalWeightKg;
    private final int    snapshotsTaken;
    private final int    rewindsPerformed;
    private final List<String> heroFinalStates;

    public VaultRunResult(int totalGoldAppraised, int cursedItemsFound,
                          double totalWeightKg, int snapshotsTaken,
                          int rewindsPerformed, List<String> heroFinalStates) {
        this.totalGoldAppraised = totalGoldAppraised;
        this.cursedItemsFound   = cursedItemsFound;
        this.totalWeightKg      = totalWeightKg;
        this.snapshotsTaken     = snapshotsTaken;
        this.rewindsPerformed   = rewindsPerformed;
        this.heroFinalStates    = List.copyOf(heroFinalStates);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════════╗\n");
        sb.append(  "║         VAULT RUN RESULT SUMMARY             ║\n");
        sb.append(  "╠══════════════════════════════════════════════╣\n");
        sb.append(String.format("║  Gold appraised   : %6d gp%-17s║%n", totalGoldAppraised, ""));
        sb.append(String.format("║  Cursed items     : %6d%-20s║%n",   cursedItemsFound, ""));
        sb.append(String.format("║  Total weight     : %9.2f kg%-14s║%n", totalWeightKg, ""));
        sb.append(String.format("║  Snapshots taken  : %6d%-20s║%n",   snapshotsTaken, ""));
        sb.append(String.format("║  Rewinds performed: %6d%-20s║%n",   rewindsPerformed, ""));
        sb.append(  "╠══════════════════════════════════════════════╣\n");
        sb.append(  "║  Final hero states:                          ║\n");
        for (String s : heroFinalStates) {
            // wrap long lines
            String line = "║    " + s;
            sb.append(line).append("\n");
        }
        sb.append(  "╚══════════════════════════════════════════════╝\n");
        return sb.toString();
    }
}
