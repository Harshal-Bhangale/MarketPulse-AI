package com.marketpulse.insight_service.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.marketpulse.insight_service.client.AnalysisClient;
import com.marketpulse.insight_service.dto.AnalysisResponseDTO;
import com.marketpulse.insight_service.dto.InsightResponseDTO;
@Service
public class InsightService {
	private static final Logger log = LoggerFactory.getLogger(InsightService.class);
	private final AnalysisClient client;
	private final ChatClient chatClient;
	public InsightService(AnalysisClient client, ChatClient.Builder builder) {
		this.client = client;
		this.chatClient = builder.build();
	}

	public InsightResponseDTO getInsights(Long productId) {

		AnalysisResponseDTO analysis = client.getAnalysis(productId);

		int health = healthScore(analysis);

		String risk = riskLevel(health);
		InsightResponseDTO response = new InsightResponseDTO();
		response.setProductId(productId);
		response.setHealthScore(health);
		response.setRiskLevel(risk);
		response.setKeyInsights(analysis.getTopIssues());
		response.setRecommendations(recommendations(analysis));
		response.setSummary(generateAiSummary(analysis, risk, health));
		return response;
	}

	private int healthScore(AnalysisResponseDTO analysis) {
		int issueWeight = analysis.getIssues().values().stream().mapToInt(Integer::intValue).sum();
		return Math.max(100 - (issueWeight * 10), 0);
	}

	private String riskLevel(int health) {
		if (health < 40)
			return "CRITICAL";
		if (health < 70)
			return "MODERATE";
		return "LOW";
	}

	private List<String> recommendations(AnalysisResponseDTO analysis) {

		List<String> actions = new ArrayList<>();

		analysis.getPriority().forEach((issue, level) -> {
			if ("HIGH".equals(level)) {
				actions.add("Urgently address " + issue + " issues");
			}
		});

		if (actions.isEmpty()) {
			actions.add("Product performance is stable");
		}

		actions.add("Monitor upcoming feedback trends");
		return actions;
	}

	private String generateAiSummary(AnalysisResponseDTO analysis, String risk, int health) {
		try {

			String prompt = String.format(
				"You are a market analyst. Given the following product data, write a concise 2-sentence insight summary.\n" +
				"Health Score: %d/100\nRisk Level: %s\nTop Issues: %s\nPriority Areas: %s",
				health, risk, analysis.getTopIssues(), analysis.getPriority()
			);

			return chatClient.prompt().user(prompt).call().content();

		} catch (RuntimeException e) {
			log.error("AI summary generation failed for health={}, risk={} → falling back to static summary", health, risk, e);
			return String.format("Product health is %d/100 with %s risk. Top issues: %s.",
				health, risk, analysis.getTopIssues());
		}
	}

	public Map<String, Object> dashboard(Long productId) {

		return Map.of("analysis", client.getAnalysis(productId), "trend", client.getTrend(productId));
	}


	public List<String> alerts(Long productId) {
		InsightResponseDTO insight = getInsights(productId);
		List<String> alerts = new ArrayList<>();
		if ("CRITICAL".equals(insight.getRiskLevel())) {
			alerts.add("Immediate attention required for this product!");
		}
		if ("MODERATE".equals(insight.getRiskLevel())) {
			alerts.add("Product quality trending downward");
		}

		return alerts;
	}
}

/*
1. Add dependency & configure API key
2. Create ChatClient instance
3. Inject using Builder pattern
4. Create prompt --> call AI --> get response


// ChatClient -> Spring AI class
private final ChatClient chatClinet;

this.chatClient = builder.build(); --> Creates actual chatClient object and assigns to class variable

chatClient.prompt().user(prompt).call().context();
 */