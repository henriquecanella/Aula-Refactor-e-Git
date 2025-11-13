public class GildedRose {
    Item[] items;
    private AtualizadorItem atualizador;

    public GildedRose(Item[] items) {
        this.items = items;
        this.atualizador = new AtualizadorItem();
    }
    public void updateQuality() {
        for (Item item : items) {
            atualizador.atualizar(item);
        }
    }
}