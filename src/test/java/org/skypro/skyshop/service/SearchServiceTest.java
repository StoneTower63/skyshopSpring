package org.skypro.skyshop.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.Collection;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {
    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    @Test
    public void testSearchWhenStorageIsEmpty() {
        Mockito.when(storageService.getAllSearchable()).thenReturn(Collections.emptyList());
        Collection<SearchResult> results = searchService.search("Хлеб");
        assertThat(results).isEmpty();
    }

    @Test
    public void testSearchWhenStorageHasObjectsButNoMatches() {
        Article testArticle = new Article(UUID.randomUUID(), "О пользе хлеба", "Хлеб всему голова");
        Mockito.when(storageService.getAllSearchable()).thenReturn(List.of(testArticle));
        Collection<SearchResult> results = searchService.search("Молоко");
        assertThat(results).isEmpty();
    }

    @Test
    public void testSearchWhenStorageHasMatchingObject() {
        SimpleProduct testProduct = new SimpleProduct(UUID.randomUUID(), "TestProduct", 100);
        Mockito.when(storageService.getAllSearchable()).thenReturn(List.of(testProduct));
        Collection<SearchResult> results = searchService.search("Test");
        assertThat(results).hasSize(1);
    }

}