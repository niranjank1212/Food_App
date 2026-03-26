package com.app.DAO;
import com.app.MODEL.MenuItem; import java.util.List;
public interface MenuItemDAO {
    boolean addMenuItem(MenuItem m);
    MenuItem getMenuItemById(int id);
    List<MenuItem> getMenuItemsByRestaurant(int restaurantId);
    List<MenuItem> getAvailableMenuItemsByRestaurant(int restaurantId);
    List<MenuItem> getVegetarianItems(int restaurantId);
    List<MenuItem> searchMenuItems(String term);
    boolean updateMenuItem(MenuItem m);
    boolean deleteMenuItem(int id);
    boolean updateItemAvailability(int id,boolean available);
}
