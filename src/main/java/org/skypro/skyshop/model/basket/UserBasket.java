package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

import java.util.List;

public class UserBasket {
    private final List<BasketItem> basketItem;
    private final int total;

    public UserBasket(List<BasketItem> basketItem) {
        this.basketItem = basketItem;
        this.total = basketItem.stream().mapToInt(item -> item.getProduct().getPrice() * item.getQuantity()).sum();
    }

    public List<BasketItem> getBasketItem() {
        return basketItem;
    }

    public int getTotal() {
        return total;
    }
}

