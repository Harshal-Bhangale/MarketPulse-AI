package com.marketpulse.feedback_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marketpulse.feedback_service.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByProductId(Long productId);

    List<Feedback> findByUsername(String username);

    long countByProductId(Long productId);
}













//public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
//	List<Feedback> findByProductId(Long productId);
//
//	void deleteByProductId(Long productId);
//
//	List<Feedback> findByUserId(Long productId);
//
//	long countByProductId(Long productId);
//}
