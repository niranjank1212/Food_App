package com.app.DAO;
import com.app.MODEL.DeliveryTracking; import java.util.List;
public interface DeliveryTrackingDAO {
    int createTracking(DeliveryTracking t);
    DeliveryTracking getLatestTracking(int orderId);
    List<DeliveryTracking> getTrackingHistory(int orderId);
    boolean updateTracking(DeliveryTracking t);
}
