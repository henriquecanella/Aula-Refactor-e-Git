public class AgedBrie extends Item {
    public AgedBrie(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void update() {
        increaseQuality(1);
        decreaseSellIn(1);

        if (sellIn < 0) {
            increaseQuality(1);
        }

        ensureQualityBounds();
    }
}
