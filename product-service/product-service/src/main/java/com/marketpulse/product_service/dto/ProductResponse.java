package com.marketpulse.product_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Response payload returned for a product")
public class ProductResponse {

	@Schema(description = "Auto-generated product ID", example = "1")
	private Long id;

	@Schema(description = "Product name", example = "Samsung Galaxy S24")
	private String name;

	@Schema(description = "Product category", example = "Electronics")
	private String category;

	@Schema(description = "Brand name", example = "Samsung")
	private String brand;

	@Schema(description = "Price in USD", example = "999.99")
	private Double price;

	@Schema(description = "Industry this product belongs to", example = "Tech")
	private String industry;

	@Schema(description = "Whether the product is active (false = soft deleted)", example = "true")
	private Boolean active;
}