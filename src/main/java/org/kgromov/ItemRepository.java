package org.kgromov;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ItemRepository {
    private final Map<Integer, Item> items = new ConcurrentHashMap<>();

    public List<Item> findAll() {
        return items.values().stream().toList();
    }

    public Item findById(int id) {
        return items.get(id);
    }

    public Item save(Item item) {
        items.put(item.getId(), item);
        return item;
    }

    public void delete(Item item) {
        items.remove(item.getId());
    }
}
