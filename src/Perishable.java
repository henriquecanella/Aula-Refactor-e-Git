public class Perishable extends Item {
    public Perishable(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void update() {
        decreaseQuality(2);
        decreaseSellIn(1);

        if (sellIn < 0) {
            decreaseQuality(3);
        }

        ensureQualityBounds();
    }
}
