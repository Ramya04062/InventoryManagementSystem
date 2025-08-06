package org.example.Service;


import org.example.Entity.Items;
import org.example.Repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ItemService {
    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Items> getAllItems() {
        return itemRepository.findAll();
    }

    public void saveItem(Items item) {
        if (item.getItemId() == null) {
            item.setCreatedAt(LocalDateTime.now());
        }
        item.setUpdatedAt(LocalDateTime.now());
        itemRepository.save(item);
    }
}
