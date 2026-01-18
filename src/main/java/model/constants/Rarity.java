package model.constants;

public enum Rarity {
    COMMON(55),
    UNCOMMON(25),
    RARE(10),
    EPIC(6),
    LEGENDARY(3),
    ARTIFACT(1);

    private final int dropChance;

    Rarity(int dropChance) {
        this.dropChance = dropChance;
    }

    public int getDropChance() {
        return dropChance;
    }
}
