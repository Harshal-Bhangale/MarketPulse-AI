package com.marketpulse.product_service.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.marketpulse.product_service.dto.ProductRequest;
import com.marketpulse.product_service.dto.ProductResponse;
import com.marketpulse.product_service.entity.Product;
import com.marketpulse.product_service.exception.ProductNotFoundException;
import com.marketpulse.product_service.repository.ProductRepository;
import com.marketpulse.product_service.service.impl.ProductServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    // Creates a fake object
    @Mock
    private ProductRepository repository;

    // Injects mocks into your class
    @InjectMocks
    private ProductServiceImpl service;

    // Marks method as test
    @Test
    void testAddProduct() {
        ProductRequest request = new ProductRequest();
        request.setName("Phone");
        request.setCategory("Electronics");
        request.setBrand("Samsung");
        request.setPrice(999.99);
        request.setIndustry("Tech");

        Product savedProduct = Product.builder()
                .id(1L).name("Phone").category("Electronics")
                .brand("Samsung").price(999.99).industry("Tech").active(true)
                .build();

        when(repository.save(any(Product.class))).thenReturn(savedProduct);

        ProductResponse response = service.addProduct(request);
        // Checks expected vs actual
        assertEquals("Phone", response.getName());
        assertEquals("Electronics", response.getCategory());
        assertEquals(true, response.getActive());
    }

    // ✅ Test getAllProducts()
    @Test
    void testGetAllProducts() {
        Product p1 = Product.builder().id(1L).name("Phone").category("Electronics").active(true).build();
        Product p2 = Product.builder().id(2L).name("Laptop").category("Electronics").active(true).build();

        when(repository.findByActiveTrue()).thenReturn(List.of(p1, p2));

        List<ProductResponse> list = service.getAllProducts();

        assertEquals(2, list.size());
        assertEquals("Phone", list.get(0).getName());
        assertEquals("Laptop", list.get(1).getName());
    }

    // ✅ Test getProductById() - found
    @Test
    void testGetProductById() {
        Product product = Product.builder()
                .id(10L).name("Laptop").category("Electronics").active(true)
                .build();

        when(repository.findById(10L)).thenReturn(Optional.of(product));

        ProductResponse response = service.getProductById(10L);

        assertEquals(10L, response.getId());
        assertEquals("Laptop", response.getName());
    }

    // ✅ Test getProductById() - not found
    @Test
    void testGetProductByIdNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.getProductById(99L));
    }

    // ✅ Test updateProduct()
    @Test
    void testUpdateProduct() {
        Product existing = Product.builder()
                .id(5L).name("Old Name").category("OldCat").active(true)
                .build();

        ProductRequest request = new ProductRequest();
        request.setName("New Name");
        request.setCategory("NewCat");
        request.setBrand("BrandX");
        request.setPrice(500.0);
        request.setIndustry("Tech");

        Product updated = Product.builder()
                .id(5L).name("New Name").category("NewCat")
                .brand("BrandX").price(500.0).industry("Tech").active(true)
                .build();

        when(repository.findById(5L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Product.class))).thenReturn(updated);

        ProductResponse response = service.updateProduct(5L, request);

        assertEquals("New Name", response.getName());
        assertEquals("NewCat", response.getCategory());
    }

    // ✅ Test deleteProduct() - hard delete
    @Test
    void testDeleteProduct() {
        Product product = Product.builder().id(100L).name("TV").active(true).build();

        when(repository.findById(100L)).thenReturn(Optional.of(product));

        service.deleteProduct(100L);

        verify(repository, times(1)).delete(product);
    }

    // ✅ Test deleteProduct() - not found
    @Test
    void testDeleteProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.deleteProduct(99L));
    }

    // ✅ Test searchProducts()
    @Test
    void testSearchProducts() {
        Product p = Product.builder().id(1L).name("TV").category("Electronics").active(true).build();

        when(repository.findByNameContainingIgnoreCase("tv")).thenReturn(List.of(p));

        List<ProductResponse> list = service.searchProducts("tv");

        assertEquals(1, list.size());
        assertEquals("TV", list.get(0).getName());
    }

    // ✅ Test getProductsByCategory()
    @Test
    void testGetProductsByCategory() {
        Product p = Product.builder().id(1L).name("Phone").category("Electronics").active(true).build();

        when(repository.findByCategoryIgnoreCaseAndActiveTrue("Electronics")).thenReturn(List.of(p));

        List<ProductResponse> list = service.getProductsByCategory("Electronics");

        assertEquals(1, list.size());
        assertEquals("Electronics", list.get(0).getCategory());
    }

    // ✅ Test getProductsByIndustry()
    @Test
    void testGetProductsByIndustry() {
        Product p = Product.builder().id(1L).name("Phone").industry("Tech").active(true).build();

        when(repository.findByIndustryIgnoreCaseAndActiveTrue("Tech")).thenReturn(List.of(p));

        List<ProductResponse> list = service.getProductsByIndustry("Tech");

        assertEquals(1, list.size());
        assertEquals("Tech", list.get(0).getIndustry());
    }

    // ✅ Test bulkAddProducts()
    @Test
    void testBulkAddProducts() {
        ProductRequest r1 = new ProductRequest();
        r1.setName("Phone"); r1.setCategory("Electronics");

        ProductRequest r2 = new ProductRequest();
        r2.setName("Laptop"); r2.setCategory("Electronics");

        Product p1 = Product.builder().id(1L).name("Phone").category("Electronics").active(true).build();
        Product p2 = Product.builder().id(2L).name("Laptop").category("Electronics").active(true).build();

        when(repository.saveAll(anyList())).thenReturn(List.of(p1, p2));

        List<ProductResponse> saved = service.bulkAddProducts(List.of(r1, r2));

        assertEquals(2, saved.size());
        assertEquals("Phone", saved.get(0).getName());
        assertEquals("Laptop", saved.get(1).getName());
    }

    // ✅ Test deactivateProduct() - soft delete
    @Test
    void testDeactivateProduct() {
        Product product = Product.builder().id(1L).name("Phone").active(true).build();

        when(repository.findById(1L)).thenReturn(Optional.of(product));
        when(repository.save(any(Product.class))).thenReturn(product);

        service.deactivateProduct(1L);

        verify(repository, times(1)).save(product);
        assertEquals(false, product.getActive());
    }

    // ✅ Test deactivateProduct() - not found
    @Test
    void testDeactivateProductNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> service.deactivateProduct(99L));
    }
}
