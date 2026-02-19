package com.gildedrose;

// DefaultUpdater.java
public class DefaultUpdater implements ItemUpdater {
    public void update(Item item) {
        item.sellIn--;
        int decrease = (item.sellIn < 0) ? 2 : 1;
        item.quality = Math.max(0, item.quality - decrease);
    }
}

