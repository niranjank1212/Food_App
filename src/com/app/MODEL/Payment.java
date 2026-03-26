package com.app.MODEL;
import java.sql.Timestamp;
public class Payment {
    private int paymentId,orderId;
    private String paymentMethod,paymentStatus,transactionId;
    private double amount; private Timestamp paymentDate;
    public Payment(){}
    public int getPaymentId(){return paymentId;} public void setPaymentId(int v){paymentId=v;}
    public int getOrderId(){return orderId;} public void setOrderId(int v){orderId=v;}
    public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String v){paymentMethod=v;}
    public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;}
    public String getTransactionId(){return transactionId;} public void setTransactionId(String v){transactionId=v;}
    public double getAmount(){return amount;} public void setAmount(double v){amount=v;}
    public Timestamp getPaymentDate(){return paymentDate;} public void setPaymentDate(Timestamp v){paymentDate=v;}
}
