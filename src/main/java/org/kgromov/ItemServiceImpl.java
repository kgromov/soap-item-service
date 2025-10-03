package org.kgromov;

import jakarta.jws.WebService;

import java.util.List;

@WebService(endpointInterface = "org.kgromov.ItemService")
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    public ItemServiceImpl() {
        this.itemRepository = new ItemRepository();
    }

    @Override
    public List<Item> getItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item getItem(int id) {
        return itemRepository.findById(id);
    }

    @Override
    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

    @Override
    public Item updateItem(Item item) {
        Item existingItem = itemRepository.findById(item.getId());
        existingItem.setTitle(item.getTitle());
        existingItem.setCompleted(item.isCompleted());
        return itemRepository.save(existingItem);
    }

    @Override
    public void deleteItem(Item item) {
        itemRepository.delete(item);
    }
}
