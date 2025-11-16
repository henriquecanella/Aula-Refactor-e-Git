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

    public void updateQuality() {
        for (Item item : items) {
            updateItemQuality(item);
        }
    }

    private void updateItemQuality(Item item) {
        updateItemQualityLogic(item);
        updateItemSellIn(item);
        if (item.sellIn < 0) {
            handleExpiredItem(item);
        }
        applyQualityBounds(item);
    }

    private void updateItemQualityLogic(Item item) {
        if (!item.name.equals(AGED_BRIE)
                && !item.name.equals(BACKSTAGE_PASS)
                && !item.name.equals(ETERNAL_ARTIFACT)) {
            if (item.quality > 0) {
                if (!item.name.equals(SULFURAS)) {
                    item.quality = item.quality - 1;
                    // Additional degradation for perishable items
                    if (item.name.contains(PERISHABLE)) {
                        item.quality = item.quality - 1;
                    }
                    // Conjured items degrade twice as fast
                    if (item.name.equals(CONJURED_CAKE)) {
                        item.quality = item.quality - 1;
                    }
                }
            }
        } else {
            if (item.quality < 50) {
                item.quality = item.quality + 1;
                if (item.name.equals(BACKSTAGE_PASS)) {
                    if (item.sellIn < 11) {
                        if (item.quality < 50) {
                            item.quality = item.quality + 1;
                        }
                    }
                    if (item.sellIn < 6) {
                        if (item.quality < 50) {
                            item.quality = item.quality + 1;
                        }
                    }
                } else if (item.name.equals(ETERNAL_ARTIFACT)) {
                    // Increases quality over time, but slowly
                    if (item.sellIn % 2 == 0) {
                        item.quality = item.quality + 1;
                    }
                }
            }
        }
    }

    private void updateItemSellIn(Item item) {
        if (!item.name.equals(SULFURAS) && !item.name.equals(ETERNAL_ARTIFACT)) {
            item.sellIn = item.sellIn - 1;
        }
    }

    private void handleExpiredItem(Item item) {
        if (!item.name.equals(AGED_BRIE)) {
            if (!item.name.equals(BACKSTAGE_PASS)) {
                if (item.quality > 0) {
                    if (!item.name.equals(SULFURAS)) {
                        item.quality = item.quality - 1;
                        if (item.name.equals(CONJURED_CAKE)) {
                            item.quality = item.quality - 1; // Extra degradation
                        }
                        // Handle perishable post-sellIn
                        if (item.name.contains(PERISHABLE)) {
                            item.quality = item.quality - 2;
                        }
                    }
                }
            } else {
                item.quality = item.quality - item.quality;
            }
        } else {
            if (item.quality < 50) {
                item.quality = item.quality + 1;
            }
        }
        // Additional logic for eternal items after sellIn (though sellIn doesn't change)
        if (item.name.equals(ETERNAL_ARTIFACT) && item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    // Ensure quality bounds
    private void applyQualityBounds(Item item) {
        if (item.name.equals(SULFURAS)) {
            return;
        }

        if (item.quality > 50) {
            item.quality = 50;
        }
        if (item.quality < 0) {
            item.quality = 0;
        }
    }
}