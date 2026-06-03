package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

@Component
@SessionScope
public class ProductBasket {
    private final Map<UUID, Integer> basket;

    public ProductBasket() {
        this.basket = new HashMap<>();
    }

    public void addProduct(UUID id) {
        basket.merge(id, 1, (oldValue, newValue) -> oldValue + 1);
    }

    public Map<UUID, Integer> getProductBasket() {
        return Collections.unmodifiableMap(basket);
    }
}
