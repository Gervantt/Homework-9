package com.narxoz.rpg.artifact;

public abstract class Artifact {
    private final String name;
    private final String description;

    protected Artifact(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName()        { return name; }
    public String getDescription() { return description; }

    /** Double-dispatch pivot — every subclass calls visitor.visit(this). */
    public abstract void accept(ArtifactVisitor visitor);

    @Override
    public String toString() { return name; }
}
