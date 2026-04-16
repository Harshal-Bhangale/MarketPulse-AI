//package com.marketpulse.analysis_service.service;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.when;
//
//import java.util.List;
//import java.util.Map;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.marketpulse.analysis_service.client.FeedbackClient;
//import com.marketpulse.analysis_service.dto.AnalysisResponseDTO;
//import com.marketpulse.analysis_service.dto.FeedbackDTO;
//
//@ExtendWith(MockitoExtension.class)
//class AnalysisServiceTest {
//
//	@Mock
//	private FeedbackClient feedbackClient;
//
//	@InjectMocks
//	private AnalysisService service;
//
//	@BeforeEach
//	void init() {
//		MockitoAnnotations.openMocks(this);
//	}
//
//	// ✅ Helper method
//	private FeedbackDTO fb(String review, int rating) {
//		FeedbackDTO dto = new FeedbackDTO();
//		dto.setReview(review);
//		dto.setRating(rating);
//		return dto;
//	}
//
//	// ✅ Test analyze()
//	@Test
//	void testAnalyze() {
//		List<FeedbackDTO> feedback = List.of(fb("Battery is weak", 4), fb("Screen cracks easily", 3),
//				fb("Phone is slow", 2), fb("Battery drains fast", 5));
//
//		when(feedbackClient.getFeedback(1L)).thenReturn(feedback);
//
//		Map<String, Integer> result = service.analyze(1L);
//
//		assertEquals(2, result.get("Battery"));
//		assertEquals(1, result.get("Screen"));
//		assertEquals(1, result.get("Performance"));
//	}
//
//	// ✅ Test topIssues()
//	@Test
//	void testTopIssues() {
//		List<FeedbackDTO> feedback = List.of(fb("Battery is weak", 4), fb("Battery drains fast", 5),
//				fb("Screen issue", 3));
//
//		when(feedbackClient.getFeedback(1L)).thenReturn(feedback);
//
//		List<String> result = service.topIssues(1L);
//
//		assertEquals("Battery", result.get(0)); // highest count
//	}
//
//	// ✅ Test priority()
//	@Test
//	void testPriority() {
//		List<FeedbackDTO> feedback = List.of(fb("Battery poor", 1), fb("Battery drains", 2), fb("Slow", 2));
//
//		when(feedbackClient.getFeedback(1L)).thenReturn(feedback);
//
//		Map<String, String> result = service.priority(1L);
//
//		assertEquals("HIGH", result.get("Battery"));
//		assertEquals("LOW", result.get("Performance"));
//	}
//
//	// ✅ Test fullAnalysis()
//	@Test
//	void testFullAnalysis() {
//		List<FeedbackDTO> feedback = List.of(fb("Battery bad", 2), fb("Slow phone", 3));
//
//		when(feedbackClient.getFeedback(2L)).thenReturn(feedback);
//
//		AnalysisResponseDTO dto = service.fullAnalysis(2L);
//
//		assertEquals(2L, dto.getProductId());
//		assertTrue(dto.getIssues().containsKey("Battery"));
//		assertTrue(dto.getIssues().containsKey("Performance"));
//		assertEquals(2, dto.getTopIssues().size());
//	}
//
//	// ✅ Test trend() (rating → count)
//	@Test
//	void testTrend() {
//		List<FeedbackDTO> feedback = List.of(fb("ok", 4), fb("good", 4), fb("bad", 2));
//
//		when(feedbackClient.getByProduct(5L)).thenReturn(feedback);
//
//		Map<Integer, Long> trend = service.trend(5L);
//
//		assertEquals(2L, trend.get(4));
//		assertEquals(1L, trend.get(2));
//	}
//
//	// ✅ Test categories()
//	@Test
//	void testCategories() {
//		List<FeedbackDTO> feedback = List.of(fb("Nice", 5), fb("Average", 3), fb("Bad", 1));
//
//		when(feedbackClient.getByProduct(7L)).thenReturn(feedback);
//
//		Map<String, Long> result = service.categories(7L);
//
//		assertEquals(1L, result.get("Positive"));
//		assertEquals(1L, result.get("Neutral"));
//		assertEquals(1L, result.get("Negative"));
//	}
//
//	// ✅ Test sentiment() → same as categories()
//	@Test
//	void testSentiment() {
//		List<FeedbackDTO> feedback = List.of(fb("Great", 5), fb("Poor", 1));
//
//		when(feedbackClient.getByProduct(9L)).thenReturn(feedback);
//
//		Map<String, Long> sentiment = service.sentiment(9L);
//
//		assertEquals(1L, sentiment.get("Positive"));
//		assertEquals(1L, sentiment.get("Negative"));
//	}
//}