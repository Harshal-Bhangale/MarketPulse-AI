package com.marketpulse.feedback_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.marketpulse.feedback_service.client.ProductClient;
import com.marketpulse.feedback_service.dto.FeedbackSummaryDTO;
import com.marketpulse.feedback_service.dto.ProductDTO;
import com.marketpulse.feedback_service.entity.Feedback;
import com.marketpulse.feedback_service.repository.FeedbackRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackService {
	private final FeedbackRepository repo;
	private final ProductClient productClient;

	public Feedback addFeedback(Feedback feedback) {
		feedback.setCreatedAt(LocalDateTime.now());
		feedback.setSentiment(calculateSentiment(feedback.getRating()));
		return repo.save(feedback);
	}

	public List<Feedback> getByProduct(Long productId) {
		return repo.findByProductId(productId);
	}

	public List<Feedback> getByUser(String username) {
		return repo.findByUsername(username);
	}

	public Feedback updateFeedback(Long id, Feedback updated) {
		Feedback feedback = repo.findById(id).orElseThrow(() -> new RuntimeException("Feedback not found"));

		feedback.setComment(updated.getComment());
		feedback.setRating(updated.getRating());
		feedback.setSentiment(calculateSentiment(updated.getRating()));
		return repo.save(feedback);
	}

	public void deleteFeedback(Long id) {
		repo.deleteById(id);
	}

	public FeedbackSummaryDTO productSummary(Long productId) {
		ProductDTO product = productClient.getProduct(productId);
		List<Feedback> list = repo.findByProductId(productId);
		double avg = list.stream().mapToInt(Feedback::getRating).average().orElse(0.0);
		String sentiment = avg >= 4 ? "POSITIVE" : avg <= 2 ? "NEGATIVE" : "NEUTRAL";

		return new FeedbackSummaryDTO(productId, product.getName(), list.size(), avg, sentiment);
	}

	private String calculateSentiment(int rating) {
		if (rating >= 4)
			return "POSITIVE";
		if (rating <= 2)
			return "NEGATIVE";
		return "NEUTRAL";
	}
}

//@Service
//public class FeedbackService {
//
//	@Autowired
//	private FeedbackRepository repo;
//
//	@Autowired
//	private ProductClient productClient;
//
//	public Feedback addFeedback(Feedback feedback) {
//		return repo.save(feedback);
//	}
//
//	public List<Feedback> getAll() {
//		return repo.findAll();
//	}
//
//	public List<Feedback> getByProduct(Long productId) {
//		return repo.findByProductId(productId);
//	}
//
//	@Transactional
//	public void deleteByProductId(Long id) {
//		repo.deleteByProductId(id);
//	}
//
//	
//	public FeedbackResponseDTO getFeedbackWithProduct(Long productId) {
//		
//		// Call Product Service
//		ProductDTO product = productClient.getProduct(productId);
//		
//		// Get Feedback
//		List<Feedback> feedbackList = repo.findByProductId(productId);
//		
//		// Combine
//		FeedbackResponseDTO response = new FeedbackResponseDTO();
//		response.setProduct(product);
//		response.setFeedbackList(feedbackList);
//	
//		return response;
//	}
//	
//	public List<Feedback> getByUser(Long userId){
//		return repo.findByUserId(userId);
//	}
//	
//	public Feedback getById(Long id) {
//		return repo.findById(id).orElseThrow(() -> new RuntimeException("Feedback not found"));
//	}
//	
//	public Feedback updateFeedback(Long id, Feedback updated) {
//	    Feedback feedback = repo.findById(id)
//	            .orElseThrow(() -> new RuntimeException("Feedback not found"));
//	 
//	    feedback.setReview(updated.getReview());
//	    feedback.setRating(updated.getRating());
//	 
//	    return repo.save(feedback);
//	}
//	public long countByProduct(Long productId) {
//	    return repo.countByProductId(productId);
//	}
//}
