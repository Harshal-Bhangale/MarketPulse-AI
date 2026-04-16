package com.marketpulse.insight_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marketpulse.insight_service.dto.InsightResponseDTO;
import com.marketpulse.insight_service.service.InsightService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/insights")
@RequiredArgsConstructor
public class InsightController {

	private final InsightService service;

	@GetMapping("/{productId}")
	public InsightResponseDTO insights(@PathVariable Long productId) {
		return service.getInsights(productId);
	}

	@GetMapping("/{productId}/dashboard")
	public Map<String, Object> dashboard(@PathVariable Long productId) {
		return service.dashboard(productId);
	}

	@GetMapping("/{productId}/alerts")
	public List<String> alerts(@PathVariable Long productId) {
		return service.alerts(productId);
	}
}



//@RestController
//@RequestMapping("/insights")
//public class InsightController {
//
//	@Autowired
//	private InsightService service;
//
//	@GetMapping("/{productId}")
//	public InsightResponseDTO getInsights(@PathVariable Long productId) {
//		return service.getInsights(productId);
//	}
//
//	@GetMapping("/{productId}/health")
//	public int health(@PathVariable Long productId) {
//		return service.healthScore(productId);
//	}
//
//	@GetMapping("/{productId}/issues")
//	public Map<String, Integer> issues(@PathVariable Long productId) {
//		return service.getIssues(productId);
//	}
//
//	@GetMapping("/{productId}/recommendations")
//	public List<String> recommendations(@PathVariable Long productId) {
//		return service.recommendations(productId);
//	}
//
//	@GetMapping("/{productId}/dashboard")
//	public Map<String, Object> dashboard(@PathVariable Long productId) {
//		return service.dashboard(productId);
//	}
//
//	@GetMapping("/{productId}/alerts")
//	public List<String> alerts(@PathVariable Long productId) {
//		return service.alerts(productId);
//	}
//}