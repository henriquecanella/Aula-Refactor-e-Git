public class EternalArtifact extends Item{
    public EternalArtifact(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void update() {
        increaseQuality(1);
    }
}
