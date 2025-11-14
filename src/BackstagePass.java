public class BackstagePass extends  Item {
    public BackstagePass(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void update() {
        if (sellIn < 0) {
            quality = 0;
        } else if (sellIn < 6) {
            increaseQuality(3);
        } else if (sellIn < 11) {
            increaseQuality(2);
        } else {
            increaseQuality(1);
        }

        decreaseSellIn(1);
        ensureQualityBounds();
    }
}
