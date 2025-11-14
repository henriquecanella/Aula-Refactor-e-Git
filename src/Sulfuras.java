public class Sulfuras extends Item {
    public Sulfuras(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void update() {
        return;
    }

    @Override
    protected void ensureQualityBounds() {
        return;
    }
}
