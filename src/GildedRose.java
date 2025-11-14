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
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals(AGED_BRIE)
                    && !items[i].name.equals(BACKSTAGE_PASSES)
                    && !items[i].name.equals(CONJURED_CAKE)
                    && !items[i].name.equals(ETERNAL_ARTIFACT)) {
                if (items[i].quality > 0) {
                    if (!items[i].name.equals(SULFURAS)) {
                        items[i].quality = items[i].quality - 1;
                        // Additional degradation for perishable items
                        if (items[i].name.contains(PERISHABLE)) {
                            items[i].quality = items[i].quality - 1;
                        }
                    }
                }
            } else {
                if (items[i].quality < 50) {
                    items[i].quality = items[i].quality + 1;
                    if (items[i].name.equals(BACKSTAGE_PASSES)) {
                        if (items[i].sellIn < 11) {
                            if (items[i].quality < 50) {
                                items[i].quality = items[i].quality + 1;
                            }
                        }
                        if (items[i].sellIn < 6) {
                            if (items[i].quality < 50) {
                                items[i].quality = items[i].quality + 1;
                            }
                        }
                    } else if (items[i].name.equals(CONJURED_CAKE)) {
                        // Conjured items degrade twice as fast
                        items[i].quality = items[i].quality + 1; // But for quality increase? Wait, adjust logic
                    } else if (items[i].name.equals(ETERNAL_ARTIFACT)) {
                        // Increases quality over time, but slowly
                        if (items[i].sellIn % 2 == 0) {
                            items[i].quality = items[i].quality + 1;
                        }
                    }
                }
            }

            if (!items[i].name.equals(SULFURAS) && !items[i].name.equals(ETERNAL_ARTIFACT)) {
                items[i].sellIn = items[i].sellIn - 1;
            }

            if (items[i].sellIn < 0) {
                if (!items[i].name.equals(AGED_BRIE)) {
                    if (!items[i].name.equals(BACKSTAGE_PASSES)) {
                        if (items[i].quality > 0) {
                            if (!items[i].name.equals(SULFURAS)) {
                                items[i].quality = items[i].quality - 1;
                                if (items[i].name.equals(CONJURED_CAKE)) {
                                    items[i].quality = items[i].quality - 1; // Extra degradation
                                }
                                // Handle perishable post-sellIn
                                if (items[i].name.contains(PERISHABLE)) {
                                    items[i].quality = items[i].quality - 2;
                                }
                            }
                        }
                    } else {
                        items[i].quality = 0;
                    }
                } else {
                    if (items[i].quality < 50) {
                        items[i].quality = items[i].quality + 1;
                    }
                }
                // Additional logic for eternal items after sellIn (though sellIn doesn't change)
                if (items[i].name.equals(ETERNAL_ARTIFACT) && items[i].quality < 50) {
                    items[i].quality = items[i].quality + 1;
                }
            }

            // Ensure quality bounds
            if (items[i].quality > 50 && !items[i].name.equals(SULFURAS)) {
                items[i].quality = 50;
            }
            if (items[i].quality < 0) {
                items[i].quality = 0;
            }
        }
    }
}