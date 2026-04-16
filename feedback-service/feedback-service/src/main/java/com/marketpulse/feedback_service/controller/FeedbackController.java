package com.marketpulse.feedback_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marketpulse.feedback_service.dto.FeedbackSummaryDTO;
import com.marketpulse.feedback_service.entity.Feedback;
import com.marketpulse.feedback_service.service.FeedbackService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/feedback")
@RequiredArgsConstructor
public class FeedbackController {
	private final FeedbackService service;

	@PostMapping
	public Feedback add(@RequestHeader("X-USERNAME") String username, @Valid @RequestBody Feedback feedback) {
		feedback.setUsername(username); 
		return service.addFeedback(feedback);
	}

	// feedback/product/1
	@GetMapping("/product/{productId}")
	public List<Feedback> byProduct(@PathVariable Long productId) {
		return service.getByProduct(productId);
	}

	@GetMapping("/user/{username}")
	public List<Feedback> byUser(@PathVariable String username) {
		return service.getByUser(username);
	}

	@PutMapping("/{id}")
	public Feedback update(@PathVariable Long id, @RequestBody Feedback feedback) {
		return service.updateFeedback(id, feedback);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteFeedback(id);
		return "Feedback deleted";
	}

	@GetMapping("/product/{productId}/summary")
	public FeedbackSummaryDTO summary(@PathVariable Long productId) {
		return service.productSummary(productId);
	}
}
