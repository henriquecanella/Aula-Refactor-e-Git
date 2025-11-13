public class AtualizadorBackstage extends AtualizadorItem {
    @Override
    public void atualizar(Item item) {
        if (item.quality < 50) {
            item.quality++;
            if (item.sellIn < 11) item.quality++;
            if (item.sellIn < 6) item.quality++;
        }
        item.sellIn--;
        if (item.sellIn < 0) item.quality = 0;
    }
}