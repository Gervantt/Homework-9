package com.narxoz.rpg.artifact;

public class Weapon extends Artifact {
    private final int damage;
    private final boolean cursed;
    private final double weightKg;

    public Weapon(String name, String description, int damage, boolean cursed, double weightKg) {
        super(name, description);
        this.damage    = damage;
        this.cursed    = cursed;
        this.weightKg  = weightKg;
    }

    public int     getDamage()   { return damage; }
    public boolean isCursed()    { return cursed; }
    public double  getWeightKg() { return weightKg; }

    @Override
    public void accept(ArtifactVisitor visitor) {
        visitor.visit(this);
    }
}
