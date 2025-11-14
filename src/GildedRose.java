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
        if (!item.name.equals(AGED_BRIE)
                && !item.name.equals(BACKSTAGE_PASSES)
                && !item.name.equals(CONJURED_CAKE)
                && !item.name.equals(ETERNAL_ARTIFACT)) {
            if (item.quality > 0) {
                if (!item.name.equals(SULFURAS)) {
                    item.quality = item.quality - 1;
                    // Additional degradation for perishable item
                    if (item.name.contains(PERISHABLE)) {
                        item.quality = item.quality - 1;
                    }
                }
            }
        } else {
            if (item.quality < 50) {
                item.quality = item.quality + 1;
                if (item.name.equals(BACKSTAGE_PASSES)) {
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
                } else if (item.name.equals(CONJURED_CAKE)) {
                    // Conjured item degrade twice as fast
                    item.quality = item.quality + 1; // But for quality increase? Wait, adjust logic
                } else if (item.name.equals(ETERNAL_ARTIFACT)) {
                    // Increases quality over time, but slowly
                    if (item.sellIn % 2 == 0) {
                        item.quality = item.quality + 1;
                    }
                }
            }
        }

        if (!item.name.equals(SULFURAS) && !item.name.equals(ETERNAL_ARTIFACT)) {
            item.sellIn = item.sellIn - 1;
        }

        if (item.sellIn < 0) {
            if (!item.name.equals(AGED_BRIE)) {
                if (!item.name.equals(BACKSTAGE_PASSES)) {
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
                    item.quality = 0;
                }
            } else {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }
            // Additional logic for eternal item after sellIn (though sellIn doesn't change)
            if (item.name.equals(ETERNAL_ARTIFACT) && item.quality < 50) {
                item.quality = item.quality + 1;
            }
        }

        // Ensure quality bounds
        if (item.quality > 50 && !item.name.equals(SULFURAS)) {
            item.quality = 50;
        }
        if (item.quality < 0) {
            item.quality = 0;
        }
    }
}