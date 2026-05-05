package com.narxoz.rpg.artifact;

public class Ring extends Artifact {
    private final int    enchantmentLevel;
    private final boolean cursed;
    private final double weightKg;

    public Ring(String name, String description, int enchantmentLevel,
                boolean cursed, double weightKg) {
        super(name, description);
        this.enchantmentLevel = enchantmentLevel;
        this.cursed           = cursed;
        this.weightKg         = weightKg;
    }

    public int     getEnchantmentLevel() { return enchantmentLevel; }
    public boolean isCursed()            { return cursed; }
    public double  getWeightKg()         { return weightKg; }

    @Override
    public void accept(ArtifactVisitor visitor) {
        visitor.visit(this);
    }
}
