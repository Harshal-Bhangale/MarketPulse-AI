package com.marketpulse.insight_service.dto;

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

//public class AnalysisResponseDTO {
//
//	private Long id;
//	private Map<String, Integer> issues;
//	private List<String> topIssues;
//	private Map<String, String> priority;
//	private double averageRating;
//
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public Map<String, Integer> getIssues() {
//		return issues;
//	}
//
//	public void setIssues(Map<String, Integer> issues) {
//		this.issues = issues;
//	}
//
//	public List<String> getTopIssues() {
//		return topIssues;
//	}
//
//	public void setTopIssues(List<String> topIssues) {
//		this.topIssues = topIssues;
//	}
//
//	public Map<String, String> getPriority() {
//		return priority;
//	}
//
//	public void setPriority(Map<String, String> priority) {
//		this.priority = priority;
//	}
//	
//	public double getAverageRating() {
//		return averageRating;
//	}
//
//	public void setAverageRating(double averageRating) {
//		this.averageRating = averageRating;
//	}
//
//}
