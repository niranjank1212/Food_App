package com.app.MODEL;
import java.sql.Timestamp; import java.util.*;
public class Cart {
    private int cartId,userId; private Timestamp createdAt,updatedAt;
    private List<CartItem> cartItems=new ArrayList<>();
    public Cart(){}
    public int getCartId(){return cartId;} public void setCartId(int v){cartId=v;}
    public int getUserId(){return userId;} public void setUserId(int v){userId=v;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp v){createdAt=v;}
    public Timestamp getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Timestamp v){updatedAt=v;}
    public List<CartItem> getCartItems(){return cartItems;} public void setCartItems(List<CartItem> v){cartItems=v;}
    public void addItem(CartItem i){cartItems.add(i);}
    public double getTotalAmount(){double t=0;for(CartItem i:cartItems)t+=i.getPrice()*i.getQuantity();return t;}
    public int getTotalItems(){int c=0;for(CartItem i:cartItems)c+=i.getQuantity();return c;}
}
