public class GildedRose {
    
    // Refactoring 1: Constantes
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured Mana Cake";
    private static final String ETERNAL_ARTIFACT = "Eternal Artifact";
    private static final String PERISHABLE_TOKEN = "Perishable";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            
            // Refactoring 3: Sulfuras é imutável, tratar primeiro e pular
            if (item.name.equals(SULFURAS)) {
                continue; 
            }

            if (!item.name.equals(ETERNAL_ARTIFACT)) {
                 item.sellIn--;
            }

            // Refactoring 3: Separação por tipo
            if (item.name.equals(AGED_BRIE)) {
                updateAgedBrie(item);
            } else if (item.name.equals(BACKSTAGE_PASSES)) {
                updateBackstagePasses(item);
            } else if (item.name.equals(ETERNAL_ARTIFACT)) {
                updateEternalArtifact(item);
            } else if (item.name.equals(CONJURED)) {
                updateConjuredItem(item);
            } else {
                updateNormalItem(item);
            }

            ensureQualityBounds(item);
        }
    }

    private void updateAgedBrie(Item item) {
        incrementQuality(item);
        if (item.sellIn < 0) {
            incrementQuality(item);
        }
    }

    private void updateBackstagePasses(Item item) {
        incrementQuality(item);

        if (item.sellIn < 10) {
            incrementQuality(item);
        }
        if (item.sellIn < 5) {
            incrementQuality(item);
        }
        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }

    private void updateEternalArtifact(Item item) {
        if (item.sellIn % 2 == 0) {
            incrementQuality(item);
        }
        if (item.sellIn < 0) {
             incrementQuality(item);
        }
    }

    private void updateConjuredItem(Item item) {
        decrementQuality(item);
        decrementQuality(item); 
        
        if (item.sellIn < 0) {
            decrementQuality(item);
            decrementQuality(item);
        }
    }

    private void updateNormalItem(Item item) {
        decrementQuality(item);
        
        if (item.name.contains(PERISHABLE_TOKEN)) {
            decrementQuality(item);
        }

        if (item.sellIn < 0) {
            decrementQuality(item);
            if (item.name.contains(PERISHABLE_TOKEN)) {
                decrementQuality(item);
            }
        }
    }

    // Refactoring 2: Métodos Auxiliares de Mutação e Limites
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
        if (item.quality > 50) item.quality = 50;
        if (item.quality < 0) item.quality = 0;
    }
}