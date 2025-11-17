public class GildedRose {
    Item[] items;

    // Refactoring 1: Constantes
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured Mana Cake";
    private static final String ETERNAL_ARTIFACT = "Eternal Artifact";
    private static final String PERISHABLE_TOKEN = "Perishable";


    public GildedRose(Item[] items) {
        this.items = items;
    }

    // Refactoring 2: Métodos Auxiliares
    private void incrementQuality(Item item) {
        if (item.quality < 50) {
            item.quality++;
        }
    }

    private void decrementQuality(Item item) {
        if (item.quality > 0) {
            item.quality--;
        }
    }
    
    private void ensureQualityBounds(Item item) {
        if (item.name.equals(SULFURAS)) {
            return;
        }
        if (item.quality > 50) item.quality = 50;
        if (item.quality < 0) item.quality = 0;
    }


    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals(AGED_BRIE)
                    && !items[i].name.equals(BACKSTAGE_PASSES)
                    && !items[i].name.equals(CONJURED)
                    && !items[i].name.equals(ETERNAL_ARTIFACT)) {
                
                if (!items[i].name.equals(SULFURAS)) {
                    decrementQuality(items[i]);
                    if (items[i].name.contains(PERISHABLE_TOKEN)) {
                        decrementQuality(items[i]);
                    }
                }

            } else {
                incrementQuality(items[i]);
                
                if (items[i].name.equals(BACKSTAGE_PASSES)) {
                    if (items[i].sellIn < 11) {
                        incrementQuality(items[i]);
                    }
                    if (items[i].sellIn < 6) {
                        incrementQuality(items[i]);
                    }
                } else if (items[i].name.equals(CONJURED)) {
                } else if (items[i].name.equals(ETERNAL_ARTIFACT)) {
                    if (items[i].sellIn % 2 != 0) {
                         decrementQuality(items[i]);
                    }
                }
            }

            if (!items[i].name.equals(SULFURAS) && !items[i].name.equals(ETERNAL_ARTIFACT)) {
                items[i].sellIn = items[i].sellIn - 1;
            }

            if (items[i].sellIn < 0) {
                if (!items[i].name.equals(AGED_BRIE)) {
                    if (!items[i].name.equals(BACKSTAGE_PASSES)) {
                        
                        if (!items[i].name.equals(SULFURAS)) {
                            decrementQuality(items[i]);
                            
                            if (items[i].name.equals(CONJURED)) {
                                decrementQuality(items[i]);
                            }
                            if (items[i].name.contains(PERISHABLE_TOKEN)) {
                                decrementQuality(items[i]);
                                decrementQuality(items[i]); 
                            }
                        }

                    } else {
                        items[i].quality = 0;                    
                    }
                } else {
                    incrementQuality(items[i]);
                }
                
                if (items[i].name.equals(ETERNAL_ARTIFACT)) {
                    incrementQuality(items[i]);
                }
            }

            ensureQualityBounds(items[i]);
        }
    }
}