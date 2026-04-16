package com.marketpulse.analysis_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marketpulse.analysis_service.dto.AnalysisResponseDTO;
import com.marketpulse.analysis_service.service.AnalysisService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/analysis")
@RequiredArgsConstructor
public class AnalysisController {

	private final AnalysisService service;

	@GetMapping("/test")
	public String test() {
		return "Analysis Service is running";
	}

	@GetMapping("/{productId}")
	public AnalysisResponseDTO analysis(@PathVariable Long productId) {
		return service.fullAnalysis(productId);
	}

	@GetMapping("/{productId}/top")
	public List<String> topIssues(@PathVariable Long productId) {
		return service.topIssues(productId);
	}

	@GetMapping("/{productId}/priority")
	public Map<String, String> priority(@PathVariable Long productId) {
		return service.priority(productId);
	}

	@GetMapping("/{productId}/trend")
	public Map<Integer, Long> trend(@PathVariable Long productId) {
		return service.trend(productId);
	}

	@GetMapping("/{productId}/sentiment")
	public Map<String, Long> sentiment(@PathVariable Long productId) {
		return service.sentiment(productId);
	}
}

//@RestController
//@RequestMapping("/analysis")
//public class AnalysisController {
//
//	@Autowired
//	private AnalysisService service;
//
//	@GetMapping("/test")
//	public String test() {
//		return "Test API Working for Analysis";
//	}
//
//	@GetMapping("/{productId}")
//	public AnalysisResponseDTO getAnalysis(@PathVariable Long productId) {
//		return service.fullAnalysis(productId);
//	}
//
//	@GetMapping("/{productId}/top")
//	public List<String> topIssues(@PathVariable Long productId) {
//		return service.topIssues(productId);
//	}
//
//	@GetMapping("/{productId}/priority")
//	public Map<String, String> priority(@PathVariable Long productId) {
//		return service.priority(productId);
//	}
//
//	@GetMapping("/{productId}/trend")
//	public Map<Integer, Long> trend(@PathVariable Long productId) {
//		return service.trend(productId);
//	}
//
//	@GetMapping("/{productId}/categories")
//	public Map<String, Long> categories(@PathVariable Long productId) {
//		return service.categories(productId);
//	}
//
//	@GetMapping("/{productId}/sentiment")
//	public Map<String, Long> sentiment(@PathVariable Long productId) {
//		return service.sentiment(productId);
//	}
//}
