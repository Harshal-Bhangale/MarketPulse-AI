//package com.marketpulse.feedback_service.service;
//
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.doNothing;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.marketpulse.feedback_service.client.ProductClient;
//import com.marketpulse.feedback_service.dto.FeedbackResponseDTO;
//import com.marketpulse.feedback_service.dto.ProductDTO;
//import com.marketpulse.feedback_service.entity.Feedback;
//import com.marketpulse.feedback_service.repository.FeedbackRepository;
//
//@ExtendWith(MockitoExtension.class)
//class FeedbackServiceTest {
//
//    @Mock
//    private FeedbackRepository repo;
//
//    @Mock
//    private ProductClient productClient;
//
//    @InjectMocks
//    private FeedbackService service;
//
//    @BeforeEach
//    void setup() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    // ✅ Test addFeedback()
//    @Test
//    void testAddFeedback() {
//        Feedback fb = new Feedback();
//        fb.setReview("Nice");
//        fb.setRating(4);
//
//        when(repo.save(any(Feedback.class))).thenReturn(fb);
//
//        Feedback saved = service.addFeedback(fb);
//
//        assertEquals("Nice", saved.getReview());
//    }
//
//    // ✅ Test getAll()
//    @Test
//    void testGetAllFeedback() {
//        Feedback f1 = new Feedback();
//        Feedback f2 = new Feedback();
//        when(repo.findAll()).thenReturn(List.of(f1, f2));
//
//        List<Feedback> list = service.getAll();
//
//        assertEquals(2, list.size());
//    }
//
//    // ✅ Test getByProduct()
//    @Test
//    void testGetByProduct() {
//        Feedback f = new Feedback();
//        when(repo.findByProductId(100L)).thenReturn(List.of(f));
//
//        List<Feedback> list = service.getByProduct(100L);
//
//        assertEquals(1, list.size());
//    }
//
//    // ✅ Test deleteByProductId()
//    @Test
//    void testDeleteByProductId() {
//        doNothing().when(repo).deleteByProductId(200L);
//
//        service.deleteByProductId(200L);
//
//        verify(repo, times(1)).deleteByProductId(200L);
//    }
//
//    // ✅ Test getFeedbackWithProduct()
//    @Test
//    void testGetFeedbackWithProduct() {
//
//        ProductDTO product = new ProductDTO();
//        product.setId(1L);
//        product.setName("Laptop");
//
//        Feedback f1 = new Feedback();
//        f1.setReview("Good");
//        Feedback f2 = new Feedback();
//        f2.setReview("Great");
//
//        when(productClient.getProduct(1L)).thenReturn(product);
//        when(repo.findByProductId(1L)).thenReturn(List.of(f1, f2));
//
//        FeedbackResponseDTO response = service.getFeedbackWithProduct(1L);
//
//        assertEquals("Laptop", response.getProduct().getName());
//        assertEquals(2, response.getFeedbackList().size());
//    }
//
//    // ✅ Test getByUser()
//    @Test
//    void testGetByUser() {
//        Feedback fb = new Feedback();
//        when(repo.findByUserId(50L)).thenReturn(List.of(fb));
//
//        List<Feedback> list = service.getByUser(50L);
//
//        assertEquals(1, list.size());
//    }
//
//    // ✅ Test getById()
//    @Test
//    void testGetById() {
//        Feedback fb = new Feedback();
//        fb.setId(10L);
//
//        when(repo.findById(10L)).thenReturn(Optional.of(fb));
//
//        Feedback found = service.getById(10L);
//
//        assertEquals(10L, found.getId());
//    }
//
//    // ✅ Test updateFeedback()
//    @Test
//    void testUpdateFeedback() {
//        Feedback existing = new Feedback();
//        existing.setId(100L);
//        existing.setReview("Old review");
//        existing.setRating(3);
//
//        Feedback updated = new Feedback();
//        updated.setReview("New review");
//        updated.setRating(5);
//
//        when(repo.findById(100L)).thenReturn(Optional.of(existing));
//        when(repo.save(any(Feedback.class))).thenReturn(existing);
//
//        Feedback result = service.updateFeedback(100L, updated);
//
//        assertEquals("New review", result.getReview());
//        assertEquals(5, result.getRating());
//    }
//
//    // ✅ Test countByProduct()
//    @Test
//    void testCountByProduct() {
//        when(repo.countByProductId(500L)).thenReturn(3L);
//
//        long count = service.countByProduct(500L);
//
//        assertEquals(3L, count);
//    }
//}