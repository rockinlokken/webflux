package com.lokken.webflux.repositories;

import com.lokken.webflux.models.Item;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ItemRepository extends ReactiveCrudRepository<Item, Long> {
    Flux<Item> findByNameContainsIgnoreCase(String name);
}
