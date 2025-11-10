package com.swift.demosse.controller;

import com.swift.demosse.entity.Item;
import com.swift.demosse.service.ItemService;
import com.swift.demosse.service.SseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private SseService sseService;

    @GetMapping("/items")
    public ResponseEntity<List<Item>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @PostMapping("/items")
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.createItem(item));
    }

    @PatchMapping("/items/{id}/status")
    public ResponseEntity<Item> updateItemStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(itemService.updateItemStatus(id, status));
    }

    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamItems() {
        return sseService.createEmitter();
    }
}