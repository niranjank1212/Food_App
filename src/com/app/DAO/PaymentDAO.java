package com.app.DAO;
import com.app.MODEL.Payment; import java.util.List;
public interface PaymentDAO {
    int createPayment(Payment p);
    Payment getPaymentById(int id);
    Payment getPaymentByOrderId(int orderId);
    boolean updatePaymentStatus(int id,String status);
    boolean updatePaymentTransaction(int id,String txnId,String status);
    List<Payment> getAllPayments();
}
