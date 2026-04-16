package com.marketpulse.feedback_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "feedback")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Feedback {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	private Long productId;

	@com.fasterxml.jackson.annotation.JsonIgnore
	private String username;

	@NotBlank
	private String comment;

	@Min(1)
	@Max(5)
	private int rating;

	// POSITIVE / NEUTRAL / NEGATIVE
	private String sentiment;

	private LocalDateTime createdAt;
}

//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Table(name = "feedback")
//public class Feedback {
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//
//	@NotNull(message = "Product ID is required")
//	private Long productId;
//	
//    @NotNull(message = "User ID is required")        // ✅ ADD THIS
//    private Long userId;
//
//	@NotBlank(message = "Review is required")
//	private String review;
//
//	@Min(1)
//	@Max(5)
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
