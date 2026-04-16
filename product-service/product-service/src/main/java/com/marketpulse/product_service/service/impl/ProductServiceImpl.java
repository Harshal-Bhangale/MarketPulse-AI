package com.marketpulse.product_service.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.marketpulse.product_service.dto.ProductRequest;
import com.marketpulse.product_service.dto.ProductResponse;
import com.marketpulse.product_service.entity.Product;
import com.marketpulse.product_service.exception.ProductNotFoundException;
import com.marketpulse.product_service.repository.ProductRepository;
import com.marketpulse.product_service.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository repository;

	@Override
	public ProductResponse addProduct(ProductRequest request) {
		Product product = Product.builder().name(request.getName()).description(request.getDescription())
				.category(request.getCategory()).brand(request.getBrand()).price(request.getPrice())
				.industry(request.getIndustry()).active(true).createdAt(LocalDateTime.now())
				.updatedAt(LocalDateTime.now()).build();

		return toResponse(repository.save(product));
	}

	@Override
	public List<ProductResponse> getAllProducts() {
		return repository.findByActiveTrue().stream().map(this::toResponse).toList();
	}

	@Override
	public ProductResponse getProductById(Long id) {
		Product product = repository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
		return toResponse(product);
	}

	@Override
	public ProductResponse updateProduct(Long id, ProductRequest request) {
		Product product = repository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

		product.setName(request.getName());
		product.setDescription(request.getDescription());
		product.setCategory(request.getCategory());
		product.setBrand(request.getBrand());
		product.setPrice(request.getPrice());
		product.setIndustry(request.getIndustry());
		product.setUpdatedAt(LocalDateTime.now());

		return toResponse(repository.save(product));
	}

	@Override
	public void deleteProduct(Long id) {
		Product product = repository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
		repository.delete(product);
	}

	@Override
	public List<ProductResponse> searchProducts(String keyword) {
		return repository.findByNameContainingIgnoreCase(keyword).stream().map(this::toResponse).toList();
	}

	@Override
	public List<ProductResponse> getProductsByCategory(String category) {
		return repository.findByCategoryIgnoreCaseAndActiveTrue(category).stream().map(this::toResponse).toList();
	}

	@Override
	public List<ProductResponse> getProductsByIndustry(String industry) {
		return repository.findByIndustryIgnoreCaseAndActiveTrue(industry).stream().map(this::toResponse).toList();
	}

	@Override
	public List<ProductResponse> bulkAddProducts(List<ProductRequest> requests) {
		List<Product> products = requests.stream()
				.map(req -> Product.builder().name(req.getName()).description(req.getDescription())
						.category(req.getCategory()).brand(req.getBrand()).price(req.getPrice())
						.industry(req.getIndustry()).active(true).createdAt(LocalDateTime.now())
						.updatedAt(LocalDateTime.now()).build())
				.toList();

		return repository.saveAll(products).stream().map(this::toResponse).toList();
	}

	@Override
	public void deactivateProduct(Long id) {
		Product product = repository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

		product.setActive(false);
		product.setUpdatedAt(LocalDateTime.now());
		repository.save(product);
	}

	private ProductResponse toResponse(Product p) {
		return ProductResponse.builder().id(p.getId()).name(p.getName()).category(p.getCategory()).brand(p.getBrand())
				.price(p.getPrice()).industry(p.getIndustry()).active(p.getActive()).build();
	}
}
