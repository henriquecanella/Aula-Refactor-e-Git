public class AtualizadorComum extends AtualizadorItem {
    @Override
    public void atualizar(Item item) {
        if (item.quality > 0) item.quality--;
        item.sellIn--;
        if (item.sellIn < 0 && item.quality > 0) item.quality--;
    }
}