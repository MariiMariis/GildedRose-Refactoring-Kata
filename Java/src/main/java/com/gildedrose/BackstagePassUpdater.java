package com.gildedrose;

public class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        item.sellIn--;
        if (item.sellIn < 0) {
            item.quality = 0;
        } else {
            int increase = 1;
            if (item.sellIn < 10) increase = 2;
            if (item.sellIn < 5) increase = 3;
            item.quality = Math.min(50, item.quality + increase);
        }
    }
}
