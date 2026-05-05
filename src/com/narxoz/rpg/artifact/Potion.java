package com.narxoz.rpg.artifact;

public class Potion extends Artifact {
    private final int    healAmount;
    private final boolean cursed;
    private final double weightKg;

    public Potion(String name, String description, int healAmount, boolean cursed, double weightKg) {
        super(name, description);
        this.healAmount = healAmount;
        this.cursed     = cursed;
        this.weightKg   = weightKg;
    }

    public int     getHealAmount() { return healAmount; }
    public boolean isCursed()      { return cursed; }
    public double  getWeightKg()   { return weightKg; }

    @Override
    public void accept(ArtifactVisitor visitor) {
        visitor.visit(this);
    }
}
