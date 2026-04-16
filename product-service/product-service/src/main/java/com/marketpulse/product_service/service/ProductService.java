package com.marketpulse.product_service.service;

import java.util.List;

import com.marketpulse.product_service.dto.ProductRequest;
import com.marketpulse.product_service.dto.ProductResponse;

public interface ProductService {

	ProductResponse addProduct(ProductRequest request);

	List<ProductResponse> getAllProducts();

	ProductResponse getProductById(Long id);

	ProductResponse updateProduct(Long id, ProductRequest request);

	void deleteProduct(Long id); // HARD DELETE

	List<ProductResponse> searchProducts(String keyword);

	List<ProductResponse> getProductsByCategory(String category);

	List<ProductResponse> getProductsByIndustry(String industry);

	List<ProductResponse> bulkAddProducts(List<ProductRequest> requests);

	void deactivateProduct(Long id); // SOFT DELETE
}