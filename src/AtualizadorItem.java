
public class AtualizadorItem {

    public void atualizar(Item item) {
        if (item.name.equals("Aged Brie")) {
            atualizarAgedBrie(item);
        } else if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            atualizarBackstagePass(item);
        } else if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            atualizarSulfuras(item);
        } else {
            atualizarComum(item);
        }
    }

    private void atualizarAgedBrie(Item item) {
        if (item.quality < 50) item.quality++;
        item.sellIn--;
    }

    private void atualizarBackstagePass(Item item) {
        if (item.quality < 50) {
            item.quality++;
            if (item.sellIn < 11) item.quality++;
            if (item.sellIn < 6) item.quality++;
        }
        item.sellIn--;
        if (item.sellIn < 0) item.quality = 0;
    }

    private void atualizarSulfuras(Item item) {
    }

    private void atualizarComum(Item item) {
        if (item.quality > 0) item.quality--;
        item.sellIn--;
        if (item.sellIn < 0 && item.quality > 0) item.quality--;
    }
}
