class BackstagePassStrategy extends BaseItemStrategy {
    @Override
    protected void updateItemQualityLogic(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
            if (item.sellIn < 11) {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }
            if (item.sellIn < 6) {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;
                }
            }
        }
    }

    @Override
    protected void handleExpiredItem(Item item) {
        item.quality = 0;
    }
}