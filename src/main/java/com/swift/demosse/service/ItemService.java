package com.swift.demosse.service;

import com.swift.demosse.entity.Item;
import com.swift.demosse.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private SseService sseService;

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    @Transactional
    public Item updateItemStatus(Long id, String status) {
        Optional<Item> itemOptional = itemRepository.findById(id);
        if (itemOptional.isPresent()) {
            Item item = itemOptional.get();
            item.setStatus(status);
            Item savedItem = itemRepository.save(item);

            // Notify all SSE clients about the update
            sseService.sendEventToAllClients(savedItem);

            return savedItem;
        }
        throw new RuntimeException("Item not found with id: " + id);
    }

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }
}