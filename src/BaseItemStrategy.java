abstract class BaseItemStrategy implements ItemUpdateStrategy {
    @Override
    public void updateItem(Item item) {
        updateItemQualityLogic(item);
        updateItemSellIn(item);
        if (item.sellIn < 0) {
            handleExpiredItem(item);
        }
        applyQualityBounds(item);
    }

    protected abstract void updateItemQualityLogic(Item item);
    protected abstract void handleExpiredItem(Item item);

    protected void updateItemSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    protected void applyQualityBounds(Item item) {
        if (item.quality > 50) {
            item.quality = 50;
        }
        if (item.quality < 0) {
            item.quality = 0;
        }
    }
}