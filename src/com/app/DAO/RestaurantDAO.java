package com.app.DAO;
import com.app.MODEL.Restaurant; import java.util.List;
public interface RestaurantDAO {
    boolean addRestaurant(Restaurant r);
    Restaurant getRestaurantById(int id);
    List<Restaurant> getAllRestaurants();
    List<Restaurant> getActiveRestaurants();
    List<Restaurant> searchRestaurants(String term);
    boolean updateRestaurant(Restaurant r);
    boolean deleteRestaurant(int id);
    boolean updateRestaurantStatus(int id,boolean active);
    boolean updateRestaurantRating(int id,double rating);
}
