public class GildedRose {
    Item[] items;

    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED_CAKE = "Conjured Mana Cake";
    private static final String ETERNAL_ARTIFACT = "Eternal Artifact";
    private static final String PERISHABLE = "Perishable";

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private ItemUpdateStrategy getStrategyForItem(Item item) {
        if (item.name.equals(SULFURAS)) {
            return new SulfurasStrategy();
        }
        if (item.name.equals(AGED_BRIE)) {
            return new AgedBrieStrategy();
        }
        if (item.name.equals(BACKSTAGE_PASS)) {
            return new BackstagePassStrategy();
        }
        if (item.name.equals(CONJURED_CAKE)) {
            return new ConjuredStrategy();
        }
        if (item.name.equals(ETERNAL_ARTIFACT)) {
            return new EternalArtifactStrategy();
        }
        if (item.name.contains(PERISHABLE)) {
            return new PerishableStrategy();
        }
        
        return new NormalItemStrategy();
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemUpdateStrategy strategy = getStrategyForItem(item);
            strategy.updateItem(item);
        }
    }
}