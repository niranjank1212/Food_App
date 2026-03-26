package com.app.MODEL;
public class OrderItem {
    private int orderItemId,orderId,itemId,quantity; private String itemName; private double price,subtotal;
    public OrderItem(){}
    public int getOrderItemId(){return orderItemId;} public void setOrderItemId(int v){orderItemId=v;}
    public int getOrderId(){return orderId;} public void setOrderId(int v){orderId=v;}
    public int getItemId(){return itemId;} public void setItemId(int v){itemId=v;}
    public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
    public String getItemName(){return itemName;} public void setItemName(String v){itemName=v;}
    public double getPrice(){return price;} public void setPrice(double v){price=v;}
    public double getSubtotal(){return subtotal;} public void setSubtotal(double v){subtotal=v;}
}
