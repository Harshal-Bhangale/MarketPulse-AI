package com.marketpulse.analysis_service.service;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.marketpulse.analysis_service.client.FeedbackClient;
import com.marketpulse.analysis_service.dto.AnalysisResponseDTO;
import com.marketpulse.analysis_service.dto.FeedbackDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnalysisService {

	private final FeedbackClient feedbackClient;

	private static final Map<String, List<String>> ISSUE_KEYWORDS = Map.of(
		"Battery",          List.of("battery", "charge"),
		"Performance",      List.of("slow", "lag"),
		"Display",          List.of("screen", "display"),
		"User Experience",  List.of("bad", "confusing")
	);


	private List<FeedbackDTO> feedbacks(Long productId) {
		return feedbackClient.getFeedbackByProduct(productId);
	}

	public Map<String, Integer> analyze(Long productId) {
		Map<String, Integer> issues = new HashMap<>();
		for (FeedbackDTO fb : feedbacks(productId)) {
			if (fb.getComment() == null)
				continue;
			String text = fb.getComment().toLowerCase(Locale.ROOT);

			ISSUE_KEYWORDS.forEach((issue, keywords) -> {
				boolean matched = keywords.stream().anyMatch(text::contains);
				if (matched) {
					issues.merge(issue, 1, Integer::sum);
				}
			});
		}

		return issues;
	}

	public List<String> topIssues(Long productId) {
		return analyze(productId).entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue())
				.map(Map.Entry::getKey).toList();
	}

	public Map<String, String> priority(Long productId) {

		Map<String, String> result = new HashMap<>();

		analyze(productId).forEach((issue, count) -> {
			result.put(issue, count >= 3 ? "HIGH" : "LOW");
		});

		return result;
	}

	public AnalysisResponseDTO fullAnalysis(Long productId) {

		AnalysisResponseDTO response = new AnalysisResponseDTO();
		response.setProductId(productId);
		response.setIssues(analyze(productId));
		response.setTopIssues(topIssues(productId));
		response.setPriority(priority(productId));

		return response;
	}

	public Map<Integer, Long> trend(Long productId) {
		return feedbacks(productId).stream()
				.collect(Collectors.groupingBy(FeedbackDTO::getRating, Collectors.counting()));
	}

	public Map<String, Long> sentiment(Long productId) {
		return feedbacks(productId).stream().collect(Collectors.groupingBy(f -> {
			if (f.getRating() >= 4)
				return "Positive";
			if (f.getRating() == 3)
				return "Neutral";
			return "Negative";
		}, Collectors.counting()));
	}
}
