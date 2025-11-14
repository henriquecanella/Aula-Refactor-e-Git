public class Conjured extends Item{
    public Conjured(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void update() {
        increaseQuality(2);
        decreaseSellIn(1);

        if (sellIn < 0) {
            decreaseQuality(4);
        }

        ensureQualityBounds();
    }
}
