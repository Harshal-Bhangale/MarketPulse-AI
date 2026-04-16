package com.marketpulse.feedback_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FeedbackSummaryDTO {
	private Long productId;
	private String productName;
	private long totalReviews;
	private double averageRating;
	private String overallSentiment;
}





































//public class FeedbackResponseDTO {
//	private ProductDTO product;
//	private List<Feedback> feedbackList;
//
//	public FeedbackResponseDTO() {
//	}
//
//	public ProductDTO getProduct() {
//		return product;
//	}
//
//	public void setProduct(ProductDTO product) {
//		this.product = product;
//	}
//
//	public List<Feedback> getFeedbackList() {
//		return feedbackList;
//	}
//
//	public void setFeedbackList(List<Feedback> feedbackList) {
//		this.feedbackList = feedbackList;
//	}
//
//}
