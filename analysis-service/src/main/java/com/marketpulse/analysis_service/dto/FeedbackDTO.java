package com.marketpulse.analysis_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackDTO {

	private Long id;
	private Long productId;
	private String comment;
	private int rating;
}

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class FeedbackDTO {
//	private Long id;
//	private Long productId;
//	private String review;
//	private int rating;
//
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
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
//	public String getReview() {
//		return review;
//	}
//
//	public void setReview(String review) {
//		this.review = review;
//	}
//
//	public int getRating() {
//		return rating;
//	}
//
//	public void setRating(int rating) {
//		this.rating = rating;
//	}
//
//}
