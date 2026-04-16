package com.marketpulse.product_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.marketpulse.product_service.dto.ProductRequest;
import com.marketpulse.product_service.dto.ProductResponse;
import com.marketpulse.product_service.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor

@Tag(name = "Product API", description = "Endpoints for managing products in MarketPulse-AI")
public class ProductController {

	private final ProductService productService;

	@Operation(summary = "Add a new product", description = "Creates a new product. ADMIN only.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Product created successfully"),
		@ApiResponse(responseCode = "403", description = "Access denied - ADMIN only")
	})
	@PostMapping
	public ProductResponse add(
			@Parameter(description = "Role from JWT token (injected by Gateway)", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@RequestBody ProductRequest request) {
		authorizeAdmin(role);
		return productService.addProduct(request);
	}

	@Operation(summary = "Get all active products", description = "Returns all products with active=true. ADMIN only.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "List of active products"),
		@ApiResponse(responseCode = "403", description = "Access denied - ADMIN only")
	})
	@GetMapping
	public List<ProductResponse> getAll(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role) {
		authorizeAdmin(role);
		return productService.getAllProducts();
	}

	@Operation(summary = "Get product by ID", description = "Returns a single product. Accessible by ADMIN, USER, and internal Feign clients.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Product found"),
		@ApiResponse(responseCode = "404", description = "Product not found"),
		@ApiResponse(responseCode = "403", description = "Access denied")
	})
	@GetMapping("/{id}")
	public ProductResponse getById(
			@Parameter(description = "Role from JWT token (optional for internal calls)") @RequestHeader(value = "X-ROLE", required = false) String role,
			@Parameter(description = "Product ID") @PathVariable Long id) {
		if (role != null) {
			authorizeUser(role);
		}
		return productService.getProductById(id);
	}

	@Operation(summary = "Update a product", description = "Updates product fields by ID. ADMIN only.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Product updated successfully"),
		@ApiResponse(responseCode = "404", description = "Product not found"),
		@ApiResponse(responseCode = "403", description = "Access denied - ADMIN only")
	})
	@PutMapping("/{id}")
	public ProductResponse update(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@Parameter(description = "Product ID") @PathVariable Long id,
			@RequestBody ProductRequest request) {
		authorizeAdmin(role);
		return productService.updateProduct(id, request);
	}

	@Operation(summary = "Hard delete a product", description = "Permanently removes a product from the database. ADMIN only.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Product permanently deleted"),
		@ApiResponse(responseCode = "404", description = "Product not found"),
		@ApiResponse(responseCode = "403", description = "Access denied - ADMIN only")
	})
	@DeleteMapping("/{id}")
	public String delete(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@Parameter(description = "Product ID") @PathVariable Long id) {
		authorizeAdmin(role);
		productService.deleteProduct(id);
		return "Product permanently deleted";
	}

	@Operation(summary = "Search products by keyword", description = "Case-insensitive search on product name. ADMIN and USER.")
	@ApiResponse(responseCode = "200", description = "Matching products returned")
	@GetMapping("/search")
	public List<ProductResponse> search(
			@Parameter(description = "Role from JWT token", example = "USER") @RequestHeader("X-ROLE") String role,
			@Parameter(description = "Search keyword", example = "phone") @RequestParam String keyword) {
		authorizeUser(role);
		return productService.searchProducts(keyword);
	}

	@Operation(summary = "Get products by category", description = "Returns active products filtered by category. ADMIN only.")
	@ApiResponse(responseCode = "200", description = "Products in category returned")
	@GetMapping("/category/{category}")
	public List<ProductResponse> byCategory(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@Parameter(description = "Category name", example = "Electronics") @PathVariable String category) {
		authorizeAdmin(role);
		return productService.getProductsByCategory(category);
	}

	@Operation(summary = "Get products by industry", description = "Returns active products filtered by industry. ADMIN only.")
	@ApiResponse(responseCode = "200", description = "Products in industry returned")
	@GetMapping("/industry/{industry}")
	public List<ProductResponse> byIndustry(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@Parameter(description = "Industry name", example = "Tech") @PathVariable String industry) {
		authorizeAdmin(role);
		return productService.getProductsByIndustry(industry);
	}

	@Operation(summary = "Bulk add products", description = "Creates multiple products in one request. ADMIN only.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "All products created successfully"),
		@ApiResponse(responseCode = "403", description = "Access denied - ADMIN only")
	})
	@PostMapping("/bulk")
	public List<ProductResponse> bulkAdd(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@RequestBody List<ProductRequest> requests) {
		authorizeAdmin(role);
		return productService.bulkAddProducts(requests);
	}

	@Operation(summary = "Soft delete a product", description = "Sets product active=false. Product stays in DB but hidden from listings. ADMIN only.")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Product deactivated successfully"),
		@ApiResponse(responseCode = "404", description = "Product not found"),
		@ApiResponse(responseCode = "403", description = "Access denied - ADMIN only")
	})
	@PutMapping("/{id}/deactivate")
	public String deactivate(
			@Parameter(description = "Role from JWT token", example = "ADMIN") @RequestHeader("X-ROLE") String role,
			@Parameter(description = "Product ID") @PathVariable Long id) {
		authorizeAdmin(role);
		productService.deactivateProduct(id);
		return "Product deactivated successfully";
	}

	private void authorizeAdmin(String role) {
		if (!"ADMIN".equalsIgnoreCase(role))
			throw new RuntimeException("Access denied: ADMIN only");
	}

	private void authorizeUser(String role) {
		if (!"ADMIN".equalsIgnoreCase(role) && !"USER".equalsIgnoreCase(role))
			throw new RuntimeException("Access denied");
	}
}