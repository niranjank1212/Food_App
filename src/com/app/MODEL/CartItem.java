package com.app.MODEL;
public class CartItem {
    private int cartItemId,cartId,itemId,quantity; private double price; private MenuItem menuItem;
    public CartItem(){}
    public int getCartItemId(){return cartItemId;} public void setCartItemId(int v){cartItemId=v;}
    public int getCartId(){return cartId;} public void setCartId(int v){cartId=v;}
    public int getItemId(){return itemId;} public void setItemId(int v){itemId=v;}
    public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
    public double getPrice(){return price;} public void setPrice(double v){price=v;}
    public MenuItem getMenuItem(){return menuItem;} public void setMenuItem(MenuItem v){menuItem=v;}
    public double getSubtotal(){return price*quantity;}
}
