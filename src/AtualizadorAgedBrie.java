public class AtualizadorAgedBrie extends AtualizadorItem {
    @Override
    public void atualizar(Item item) {
        if (item.quality < 50) item.quality++;
        item.sellIn--;
    }
}