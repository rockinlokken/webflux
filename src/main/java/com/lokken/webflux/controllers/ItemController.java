package com.lokken.webflux.controllers;

import com.lokken.webflux.models.Item;
import com.lokken.webflux.services.ItemService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController("/web_items/v1")
public class ItemController {
    final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/items")
    public Flux<Item> getItems() {
        return itemService.getAll();
    }

    @GetMapping("/items/{item_id}") public Mono<Item> getItem(@PathVariable long item_id) {
        return itemService.getById(item_id);
    }

    @PostMapping("/items") public Mono<Item> createItem(@RequestBody Item item) {
        return itemService.create(item);
    }

    @PutMapping("/items/{item_id}") public Mono<Item> updateItem(@PathVariable long item_id, @RequestBody Item item) {
        return itemService.update(item_id, item);
    }

    @DeleteMapping("/items/{item_id}") public Mono<Void> deleteItem(@PathVariable long item_id) {
        return itemService.delete(item_id);
    }
}
