//package com.marketpulse.insight_service.service;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.Mockito.when;
//
//import java.util.List;
//import java.util.Map;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.marketpulse.insight_service.client.AnalysisClient;
//import com.marketpulse.insight_service.dto.AnalysisResponseDTO;
//import com.marketpulse.insight_service.dto.InsightResponseDTO;
//
//@ExtendWith(MockitoExtension.class)
//class InsightServiceTest {
//
//	@Mock
//	private AnalysisClient analysisClient;
//
//	@InjectMocks
//	private InsightService service;
//
//	@BeforeEach
//	void setup() {
//		MockitoAnnotations.openMocks(this);
//	}
//
//	// ✅ Helper method to build AnalysisResponseDTO
//	private AnalysisResponseDTO analysis(Map<String, Integer> issues, List<String> top, double avg,
//			Map<String, String> priority) {
//
//		AnalysisResponseDTO dto = new AnalysisResponseDTO();
//		dto.setIssues(issues);
//		dto.setTopIssues(top);
//		dto.setAverageRating(avg);
//		dto.setPriority(priority);
//		return dto;
//	}
//
//	// ✅ Test getInsights()
//	@Test
//	void testGetInsights() {
//
//		AnalysisResponseDTO analysis = analysis(Map.of("Battery", 5, "Screen", 2), List.of("Battery", "Screen"), 4.0,
//				Map.of("priorityIssue", "Battery"));
//
//		when(analysisClient.getAnalysis(10L)).thenReturn(analysis);
//
//		InsightResponseDTO result = service.getInsights(10L);
//
//		assertEquals(10L, result.getProductId());
//		assertEquals(List.of("Battery", "Screen"), result.getInsights());
//		assertEquals("Battery is the most common issue", result.getSummary());
//	}
//
//	// ✅ Test healthScore()
//	@Test
//	void testHealthScore() {
//		AnalysisResponseDTO analysis = analysis(Map.of("Battery", 3, "Screen", 1), // total = 4 issues
//				List.of(), 4.0, Map.of());
//
//		when(analysisClient.getAnalysis(5L)).thenReturn(analysis);
//
//		int score = service.healthScore(5L);
//
//		assertEquals(100 - (4 * 10), score); // 60
//	}
//
//	// ✅ Test getIssues()
//	@Test
//	void testGetIssues() {
//
//		AnalysisResponseDTO analysis = analysis(Map.of("Battery", 2, "Slow", 1), List.of(), 3.0, Map.of());
//
//		when(analysisClient.getAnalysis(20L)).thenReturn(analysis);
//
//		Map<String, Integer> result = service.getIssues(20L);
//
//		assertEquals(2, result.get("Battery"));
//		assertEquals(1, result.get("Slow"));
//	}
//
//	// ✅ Test recommendations()
//	@Test
//	void testRecommendations() {
//		Map<String, String> priority = Map.of("priorityIssue", "Battery");
//
//		when(analysisClient.getPriority(7L)).thenReturn(priority);
//
//		List<String> list = service.recommendations(7L);
//
//		assertEquals("Fix: Battery", list.get(0));
//		assertEquals("Improve product quality", list.get(1));
//		assertEquals("Monitor user feedback continuously", list.get(2));
//	}
//
//	// ✅ Test dashboard()
//	@Test
//	void testDashboard() {
//		AnalysisResponseDTO analysis = analysis(Map.of("Battery", 3), List.of("Battery"), 4.5,
//				Map.of("priorityIssue", "Battery"));
//
//		// Correct trend map type
//		Map<Integer, Long> trend = Map.of(5, 10L);
//
//		// Correct priority map
//		Map<String, String> priority = Map.of("priorityIssue", "Battery");
//
//		// Mocking the client responses
//		when(analysisClient.getAnalysis(11L)).thenReturn(analysis);
//		when(analysisClient.getTrend(11L)).thenReturn(trend);
//		when(analysisClient.getPriority(11L)).thenReturn(priority);
//
//		Map<String, Object> dash = service.dashboard(11L);
//
//		assertEquals(analysis, dash.get("analysis"));
//		assertEquals(trend, dash.get("trend"));
//		assertEquals(priority, dash.get("priority"));
//	}
//
//	// ✅ Test alerts()
//	@Test
//	void testAlertsLowQuality() {
//		AnalysisResponseDTO dto = analysis(Map.of(), List.of(), 2.0, // average < 2.5
//				Map.of());
//
//		when(analysisClient.getAnalysis(1L)).thenReturn(dto);
//
//		List<String> alerts = service.alerts(1L);
//
//		assertEquals(1, alerts.size());
//		assertTrue(alerts.get(0).contains("very low"));
//	}
//
//	// ✅ Test alertsNeedsImprovement()
//	@Test
//	void testAlertsNeedsImprovement() {
//		AnalysisResponseDTO dto = analysis(Map.of(), List.of(), 3.0, // avg between 2.5 and 3.5
//				Map.of());
//
//		when(analysisClient.getAnalysis(2L)).thenReturn(dto);
//
//		List<String> alerts = service.alerts(2L);
//
//		assertEquals(1, alerts.size());
//		assertTrue(alerts.get(0).contains("Needs improvement"));
//	}
//
//	// ✅ Test alertsNoIssues()
//	@Test
//	void testAlertsNoWarnings() {
//		AnalysisResponseDTO dto = analysis(Map.of(), List.of(), 4.8, // good rating
//				Map.of());
//
//		when(analysisClient.getAnalysis(3L)).thenReturn(dto);
//
//		List<String> alerts = service.alerts(3L);
//
//		assertTrue(alerts.isEmpty());
//	}
//}