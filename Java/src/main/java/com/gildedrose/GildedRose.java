package com.gildedrose;

public class GildedRose {
    Item[] items;
    /**
     * AVALIAÇÃO DE DESIGN - GILDED ROSE REFATORADO - Exercício 5
     * * 1. A estrutura atual facilita muito a adição de novos itens pois se adequa ao Princípio Aberto-Fechado (OCP):
     * O código está "fechado" para alteração e "aberto" para extensão (basta criar uma nova classe que implementa ItemUpdater).
     * * 2. Princípio da Responsabilidade Única (SRP): Sim, cada classe ItemUpdater tem apenas uma
     * responsabilidade: aplicar as regras de negócio específicas de um único tipo de item.
     * Isso evita que mudanças em u item afetem os outros.
     * * 3. Princípio de Substituição de Liskov (LSP): Não há violações. Todas as subclasses de
     * ItemUpdater cumprem o contrato da interface sem alterar o comportamento esperado pelo
     * sistema, que garante que o loop na classe GildedRose funcione para qualquer item.
     */
    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            getUpdater(item).update(item);
        }
    }

    private ItemUpdater getUpdater(Item item) {
        switch (item.name) {
            case "Aged Brie":
                return new AgedBrieUpdater();
            case "Sulfuras, Hand of Ragnaros":
                return new SulfurasUpdater();
            case "Backstage passes to a TAFKAL80ETC concert":
                return new BackstagePassUpdater();
        }
        if (item.name.startsWith("Conjured")) return new ConjuredItemUpdater();
        return new DefaultUpdater();
    }
}
