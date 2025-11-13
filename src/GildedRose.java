public class GildedRose {
    private Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            getAtualizador(item).atualizar(item);
        }
    }

    private AtualizadorItem getAtualizador(Item item) {
        switch (item.name) {
            case "Aged Brie":
                return new AtualizadorAgedBrie();
            case "Backstage passes to a TAFKAL80ETC concert":
                return new AtualizadorBackstage();
            case "Sulfuras, Hand of Ragnaros":
                return new AtualizadorSulfuras();
            default:
                return new AtualizadorComum();
        }
    }
}
