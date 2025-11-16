class EternalArtifactStrategy extends BaseItemStrategy {
    @Override
    protected void updateItemQualityLogic(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
            
            if (item.sellIn % 2 == 0) {
                if (item.quality < 50) {
                     item.quality = item.quality + 1;
                }
            }
        }
    }

    @Override
    protected void handleExpiredItem(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }
    }

    @Override
    protected void updateItemSellIn(Item item) {}
}