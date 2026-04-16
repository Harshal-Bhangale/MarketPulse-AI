package com.marketpulse.product_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Request payload for creating or updating a product")
public class ProductRequest {

	@Schema(description = "Product name", example = "Samsung Galaxy S24")
	private String name;

	@Schema(description = "Product description", example = "Latest flagship smartphone")
	private String description;

	@Schema(description = "Product category", example = "Electronics")
	private String category;

	@Schema(description = "Brand name", example = "Samsung")
	private String brand;

	@Schema(description = "Price in USD", example = "999.99")
	private Double price;

	@Schema(description = "Industry this product belongs to", example = "Tech")
	private String industry;
}