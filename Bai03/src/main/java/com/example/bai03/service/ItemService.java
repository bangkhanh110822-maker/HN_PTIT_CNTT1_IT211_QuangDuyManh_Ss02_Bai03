package com.example.bai03.service;

import com.example.bai03.model.Item;
import com.example.bai03.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ItemService {
    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Optional<Item> findById(Long id) {
        return itemRepository.findById(id);
    }

    public Item create(Item item) {
        item.setId(null);
        return itemRepository.save(item);
    }

    public Optional<Item> update(Long id, Item item) {
        return itemRepository.findById(id).map(existing -> {
            existing.setName(item.getName());
            existing.setSku(item.getSku());
            existing.setQuantity(item.getQuantity());
            existing.setPrice(item.getPrice());
            return itemRepository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (!itemRepository.existsById(id)) {
            return false;
        }
        itemRepository.deleteById(id);
        return true;
    }
}
