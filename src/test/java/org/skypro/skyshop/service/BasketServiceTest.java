package org.skypro.skyshop.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.junit.jupiter.api.Test;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.basket.UserBasket;

import java.util.*;


@ExtendWith(MockitoExtension.class)
class BasketServiceTest {
    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    public void testAddProductWhenProductDoesNotExistShouldThrowException() {
        UUID invalidId = UUID.randomUUID();
        Mockito.when(storageService.getProductById(invalidId)).thenReturn(Optional.empty());
        assertThrows(NoSuchProductException.class, () -> basketService.addProduct(invalidId));
    }

    @Test
    public void testAddProductWhenProductExistsShouldCallBasket() {
        UUID validId = UUID.randomUUID();
        Product testProduct = new SimpleProduct(validId, "Молоко", 100);
        Mockito.when(storageService.getProductById(validId)).thenReturn(Optional.of(testProduct));
        basketService.addProduct(validId);
        Mockito.verify(productBasket, Mockito.times(1)).addProduct(validId);
    }

    @Test
    public void testGetUserBasketWhenBasketIsEmptyShouldReturnEmptyUserBasket() {
        Mockito.when(productBasket.getProductBasket()).thenReturn(Collections.emptyMap());
        UserBasket userBasket = basketService.getUserBasket();
        assertThat(userBasket.getBasketItem()).isEmpty();
        assertThat(userBasket.getTotal()).isZero();
    }

    @Test
    public void testGetUserBasketWhenBasketHasItemsShouldReturnCorrectUserBasket() {
        UUID productId = UUID.randomUUID();
        Product testProduct = new SimpleProduct(productId, "Молоко", 100);
        Mockito.when(productBasket.getProductBasket()).thenReturn(Map.of(productId, 2));
        Mockito.when(storageService.getProductById(productId)).thenReturn(Optional.of(testProduct));
        UserBasket userBasket = basketService.getUserBasket();
        assertThat(userBasket.getBasketItem()).hasSize(1);
        assertThat(userBasket.getTotal()).isEqualTo(200);
    }
}