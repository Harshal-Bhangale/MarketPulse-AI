package com.marketpulse.insight_service.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.marketpulse.insight_service.dto.AnalysisResponseDTO;

@FeignClient(name = "ANALYSIS-SERVICE")
public interface AnalysisClient {

	@GetMapping("/analysis/{productId}")
	AnalysisResponseDTO getAnalysis(@PathVariable Long productId);

	@GetMapping("/analysis/{productId}/trend")
	Map<Integer, Long> getTrend(@PathVariable Long productId);
}
