class NormalItemStrategy extends BaseItemStrategy {
    @Override
    protected void updateItemQualityLogic(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }

    @Override
    protected void handleExpiredItem(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }
}