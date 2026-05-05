package com.narxoz.rpg.artifact;

public class Scroll extends Artifact {
    private final String spellName;
    private final int    manaCost;
    private final boolean cursed;
    private final double weightKg;

    public Scroll(String name, String description, String spellName, int manaCost,
                  boolean cursed, double weightKg) {
        super(name, description);
        this.spellName = spellName;
        this.manaCost  = manaCost;
        this.cursed    = cursed;
        this.weightKg  = weightKg;
    }

    public String  getSpellName() { return spellName; }
    public int     getManaCost()  { return manaCost; }
    public boolean isCursed()     { return cursed; }
    public double  getWeightKg()  { return weightKg; }

    @Override
    public void accept(ArtifactVisitor visitor) {
        visitor.visit(this);
    }
}
