public class Item {
    public String name;
    public int sellIn;
    public int quality;

    public Item(String name, int sellIn, int quality) {
        this.name = name;
        this.sellIn = sellIn;
        this.quality = quality;
    }

    @Override
    public String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }

    protected void increaseQuality(int amount) {
        quality = Math.min(50, quality + amount);
    }

    protected void decreaseQuality(int amount) {
        quality = Math.max(0, quality - amount);
    }

    protected void decreaseSellIn(int amount) {
        sellIn = sellIn - amount;
    }

    protected void ensureQualityBounds() {
        if (quality > 50) {
            quality = 50;
        }
        if (quality < 0) {
            quality = 0;
        }
    }

    public void update() {
        decreaseQuality(1);
        decreaseSellIn(1);

        if (sellIn < 0) {
            decreaseQuality(1);
        }

        ensureQualityBounds();
    }

    public static Item createItem(String name, int sellIn, int quality) {
        switch (name) {
            case "Aged Brie":
                return new AgedBrie(name, sellIn, quality);
            case "Sulfuras, Hand of Ragnaros":
                return new Sulfuras(name, sellIn, quality);
            case "Backstage passes to a TAFKAL80ETC concert":
                return new BackstagePass(name, sellIn, quality);
            case "Conjured Mana Cake":
                return new Conjured(name, sellIn, quality);
            case "Eternal Artifact":
                return new EternalArtifact(name, sellIn, quality);
            default:
                return new Item(name, sellIn, quality);
        }
    }

}