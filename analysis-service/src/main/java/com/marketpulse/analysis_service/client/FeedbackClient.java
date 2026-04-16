package com.marketpulse.analysis_service.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.marketpulse.analysis_service.dto.FeedbackDTO;

@FeignClient(name = "FEEDBACK-SERVICE")
public interface FeedbackClient {

	@GetMapping("/feedback/product/{productId}")
	List<FeedbackDTO> getFeedbackByProduct(@PathVariable Long productId);
}
