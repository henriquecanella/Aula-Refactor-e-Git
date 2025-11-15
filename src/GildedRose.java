public class GildedRose {

    public static final String AGED_BRIE = "Aged Brie";
    public static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    public static final String CONJURED_CAKE = "Conjured Mana Cake";
    public static final String ETERNAL_ARTIFACT = "Eternal Artifact";
    public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String PERISHABLE = "Perishable";
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateSingleItem(item);
        }
    }

    private void updateSingleItem(Item item) {
        if (item.name.equals(SULFURAS)) {
            return;
        }

        updateItemQuality(item);

        updateItemSellIn(item);

        if (item.sellIn < 0) {
            handleExpiredItem(item);
        }

        enforceQualityBounds(item);
    }

    private void updateItemQuality(Item item) {
        switch (item.name) {
            case AGED_BRIE -> increaseQuality(item, 1);
            case BACKSTAGE_PASSES -> updateBackstagePassQuality(item);
            case CONJURED_CAKE -> increaseQuality(item, 2);
            case ETERNAL_ARTIFACT -> {
                increaseQuality(item, 1);
                updateEternalArtifactQuality(item);
            }
            default -> {
                decreaseQuality(item, 1);
                if (item.name.contains(PERISHABLE)) {
                    decreaseQuality(item, 1); // extra degradation
                }
            }
        }
    }

    private void updateItemSellIn(Item item) {
        if (!item.name.equals(ETERNAL_ARTIFACT)) {
            item.sellIn = item.sellIn - 1;
        }
    }

    private void handleExpiredItem(Item item) {
        switch (item.name) {
            case AGED_BRIE -> increaseQuality(item, 1); // keeps improving
            case BACKSTAGE_PASSES -> item.quality = 0; // loses all value
            case ETERNAL_ARTIFACT -> increaseQuality(item, 1);
            case CONJURED_CAKE -> decreaseQuality(item, 2); // degrades twice as fast
            default -> {
                decreaseQuality(item, 1);
                if (item.name.contains(PERISHABLE)) {
                    decreaseQuality(item, 2);
                }
            }
        }
    }

    private void enforceQualityBounds(Item item) {
        if (item.quality > 50) {
            item.quality = 50;
        } else if (item.quality < 0) {
            item.quality = 0;
        }
    }

    private void increaseQuality(Item item, int amount) {
        if (item.quality < 50) {
            item.quality = item.quality + amount;
        }
    }

    private void decreaseQuality(Item item, int amount) {
        if (item.quality < 0) {
            item.quality = item.quality - amount;
        }
    }

    private void updateBackstagePassQuality(Item item) {
        increaseQuality(item, 1);
        if (item.sellIn < 11) {
            increaseQuality(item, 1);
        }
        if (item.sellIn < 6) {
            increaseQuality(item, 1);
        }
    }

    private void updateEternalArtifactQuality(Item item) {
        if (item.sellIn % 2 == 0) {
            increaseQuality(item, 1);
        }
    }
}