class PerishableStrategy extends BaseItemStrategy {
    @Override
    protected void updateItemQualityLogic(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 2;
        }
    }

    @Override
    protected void handleExpiredItem(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 3;
        }
    }
}