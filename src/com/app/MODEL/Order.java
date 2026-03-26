package com.app.MODEL;
import java.sql.Timestamp; import java.util.*;
public class Order {
    private int orderId,userId,restaurantId; private Integer deliveryPartnerId;
    private String orderStatus,deliveryAddress,paymentMethod,paymentStatus;
    private double totalAmount,deliveryCharge,taxAmount,discountAmount,finalAmount;
    private Timestamp orderDate,estimatedDeliveryTime,actualDeliveryTime;
    private List<OrderItem> orderItems=new ArrayList<>(); private Restaurant restaurant;
    public Order(){}
    public int getOrderId(){return orderId;} public void setOrderId(int v){orderId=v;}
    public int getUserId(){return userId;} public void setUserId(int v){userId=v;}
    public int getRestaurantId(){return restaurantId;} public void setRestaurantId(int v){restaurantId=v;}
    public Integer getDeliveryPartnerId(){return deliveryPartnerId;} public void setDeliveryPartnerId(Integer v){deliveryPartnerId=v;}
    public String getOrderStatus(){return orderStatus;} public void setOrderStatus(String v){orderStatus=v;}
    public String getDeliveryAddress(){return deliveryAddress;} public void setDeliveryAddress(String v){deliveryAddress=v;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String v){paymentMethod=v;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
    public double getTotalAmount(){return totalAmount;} public void setTotalAmount(double v){totalAmount=v;}
    public double getDeliveryCharge(){return deliveryCharge;} public void setDeliveryCharge(double v){deliveryCharge=v;}
    public double getTaxAmount(){return taxAmount;} public void setTaxAmount(double v){taxAmount=v;}
    public double getDiscountAmount(){return discountAmount;} public void setDiscountAmount(double v){discountAmount=v;}
    public double getFinalAmount(){return finalAmount;} public void setFinalAmount(double v){finalAmount=v;}
    public Timestamp getOrderDate(){return orderDate;} public void setOrderDate(Timestamp v){orderDate=v;}
    public Timestamp getEstimatedDeliveryTime(){return estimatedDeliveryTime;} public void setEstimatedDeliveryTime(Timestamp v){estimatedDeliveryTime=v;}
    public Timestamp getActualDeliveryTime(){return actualDeliveryTime;} public void setActualDeliveryTime(Timestamp v){actualDeliveryTime=v;}
    public List<OrderItem> getOrderItems(){return orderItems;} public void setOrderItems(List<OrderItem> v){orderItems=v;}
    public Restaurant getRestaurant(){return restaurant;} public void setRestaurant(Restaurant v){restaurant=v;}
    public void addOrderItem(OrderItem i){orderItems.add(i);}
}
