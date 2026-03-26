package com.app.DAO;
import com.app.MODEL.Review; import java.util.List;
public interface ReviewDAO {
    boolean addReview(Review r);
    List<Review> getReviewsByRestaurant(int restaurantId);
    List<Review> getReviewsByUser(int userId);
    boolean deleteReview(int id);
    double getAverageRating(int restaurantId);
    boolean hasUserReviewedOrder(int userId,int orderId);
}
