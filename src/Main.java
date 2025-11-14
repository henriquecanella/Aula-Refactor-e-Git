public class Main {
    public static void main(String[] args) {
        Item[] items = new Item[] {
                Item.createItem("+5 Dexterity Vest", 10, 20),
                Item.createItem("Aged Brie", 2, 0),
                Item.createItem("Elixir of the Mongoose", 5, 7),
                Item.createItem("Sulfuras, Hand of Ragnaros", 0, 80),
                Item.createItem("Backstage passes to a TAFKAL80ETC concert", 15, 20),
                Item.createItem("Conjured Mana Cake", 3, 6),
                Item.createItem("Eternal Artifact", 5, 40),
                Item.createItem("Perishable Fruit", 4, 10)
        };

        GildedRose app = new GildedRose(items);

        // Simulate one day
        app.updateQuality();

        // Print updated items
        for (Item item : items) {
            System.out.println(item);
        }
    }
}