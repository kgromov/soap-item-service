package org.kgromov;

import jakarta.inject.Inject;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService(endpointInterface = "org.kgromov.ItemService")
public class ItemServiceImpl implements ItemService {
    @Inject
    private ItemRepository itemRepository;

//    @WebMethod
    @Override
    public List<Item> getItems() {
        return itemRepository.findAll();
    }

//    @WebMethod
    @Override
    public Item getItem(int id) {
        return itemRepository.findById(id);
    }

//    @WebMethod
    @Override
    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

//    @WebMethod
    @Override
    public Item updateItem(Item item) {
        Item existingItem = itemRepository.findById(item.getId());
        existingItem.setTitle(item.getTitle());
        existingItem.setCompleted(item.isCompleted());
        return itemRepository.save(existingItem);
    }

//    @WebMethod
    @Override
    public void deleteItem(Item item) {
        itemRepository.delete(item);
    }
}
