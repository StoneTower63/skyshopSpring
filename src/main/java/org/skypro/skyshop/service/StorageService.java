package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new java.util.HashMap<>();
        this.articles = new java.util.HashMap<>();
        addTestData();
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchable() {
        Collection<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    private void addTestData() {
        UUID bredId = UUID.randomUUID();
        products.put(bredId, new SimpleProduct(bredId, "Хлеб", 56));

        UUID milkId = UUID.randomUUID();
        products.put(milkId, new SimpleProduct(milkId, "Молоко", 124));

        UUID meatId = UUID.randomUUID();
        products.put(meatId, new SimpleProduct(meatId, "Мясо", 1200));

        UUID eggsId = UUID.randomUUID();
        products.put(eggsId, new SimpleProduct(eggsId, "Яйца", 104));

        UUID tomatoesId = UUID.randomUUID();
        products.put(tomatoesId, new DiscountedProduct(tomatoesId, "Помидоры", 390, 20));

        UUID bananasId = UUID.randomUUID();
        products.put(bananasId, new FixPriceProduct(bananasId, "Бананы"));

        UUID breadArticleId = UUID.randomUUID();
        articles.put(breadArticleId, new Article(breadArticleId, "О пользе хлеба", "Хлеб всему голова..."));

        UUID meatArticleId = UUID.randomUUID();
        articles.put(meatArticleId, new Article(meatArticleId, "Как готовить мясо", "Мясо лучше всего жарить..."));
    }
}
