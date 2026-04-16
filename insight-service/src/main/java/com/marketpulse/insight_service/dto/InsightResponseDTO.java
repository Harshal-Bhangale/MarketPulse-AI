package com.marketpulse.insight_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class InsightResponseDTO {

	private Long productId;
	private int healthScore;
	private String riskLevel;
	private List<String> keyInsights;
	private List<String> recommendations;
	private String summary;
}

//public class InsightResponseDTO {
//	private Long productId;
//	private List<String> insights;
//	private String summary;
//
//	public InsightResponseDTO() {
//	}
//
//	public Long getProductId() {
//		return productId;
//	}
//
//	public void setProductId(Long productId) {
//		this.productId = productId;
//	}
//
//	public List<String> getInsights() {
//		return insights;
//	}
//
//	public void setInsights(List<String> insights) {
//		this.insights = insights;
//	}
//
//	public String getSummary() {
//		return summary;
//	}
//
//	public void setSummary(String summary) {
//		this.summary = summary;
//	}
//
//}
