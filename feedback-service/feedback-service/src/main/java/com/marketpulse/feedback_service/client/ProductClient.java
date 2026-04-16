package com.marketpulse.feedback_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.marketpulse.feedback_service.dto.ProductDTO;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {

    @GetMapping("/products/{id}")
    ProductDTO getProduct(@PathVariable Long id);
}
























//@FeignClient(name ="PRODUCT-SERVICE")
//public interface ProductClient {
//	
//	@GetMapping("/products/{id}")
//	ProductDTO getProduct(@PathVariable Long id);
//}
