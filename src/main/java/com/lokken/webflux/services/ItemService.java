package com.lokken.webflux.services;

import com.lokken.webflux.models.Item;
import com.lokken.webflux.repositories.ItemRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ItemService {
    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Flux<Item> getAll() {
        return this.itemRepository.findAll();
    }

    public Mono<Item> getById(long id) {
        return this.itemRepository.findById(id);
    }

    public Mono<Item> create(Item item) {
        return this.itemRepository.save(item);
    }

    public Mono<Item> update(Long id, Item updatedItem) {
        return itemRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(updatedItem.getName());
                    existing.setDescription(updatedItem.getDescription());
                    existing.setPrice(updatedItem.getPrice());
                    return Mono.just(existing);
                });
    }

    public Mono<Void> delete(long id) {
        return this.itemRepository.deleteById(id);
    }
}
