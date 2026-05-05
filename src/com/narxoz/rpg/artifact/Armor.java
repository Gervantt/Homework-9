package com.narxoz.rpg.artifact;

public class Armor extends Artifact {
    private final int    defense;
    private final boolean cursed;
    private final double weightKg;

    public Armor(String name, String description, int defense, boolean cursed, double weightKg) {
        super(name, description);
        this.defense   = defense;
        this.cursed    = cursed;
        this.weightKg  = weightKg;
    }

    public int     getDefense()  { return defense; }
    public boolean isCursed()    { return cursed; }
    public double  getWeightKg() { return weightKg; }

    @Override
    public void accept(ArtifactVisitor visitor) {
        visitor.visit(this);
    }
}
