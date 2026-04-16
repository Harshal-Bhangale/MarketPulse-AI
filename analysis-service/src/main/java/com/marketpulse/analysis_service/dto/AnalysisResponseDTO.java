package com.marketpulse.analysis_service.dto;

import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class AnalysisResponseDTO {

	private Long productId;
	private Map<String, Integer> issues;
	private List<String> topIssues;
	private Map<String, String> priority;
}
