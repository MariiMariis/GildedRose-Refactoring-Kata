package com.gildedrose;

public class ConjuredItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        item.sellIn--;
        // Itens conjurados perdem qualidade 2x mais rápido que o normal
        int degradation = (item.sellIn < 0) ? 4 : 2;
        item.quality = Math.max(0, item.quality - degradation);
    }
}
