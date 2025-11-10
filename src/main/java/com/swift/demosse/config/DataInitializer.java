package com.swift.demosse.config;


import com.swift.demosse.entity.Item;
import com.swift.demosse.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize with some sample data
        if (itemRepository.count() == 0) {
            itemRepository.save(new Item("Task 1", "ENABLED"));
            itemRepository.save(new Item("Task 2", "ENABLED"));
            itemRepository.save(new Item("Task 3", "ENABLED"));
            itemRepository.save(new Item("Task 4", "ENABLED"));
            itemRepository.save(new Item("Task 5", "ENABLED"));
        }
    }
}