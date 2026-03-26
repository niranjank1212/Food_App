package com.app.DAO;
import com.app.MODEL.*; import java.util.List;
public interface CartDAO {
    int createCart(int userId);
    Cart getCartByUserId(int userId);
    Cart getCartById(int cartId);
    boolean addItemToCart(int cartId,int itemId,int qty,double price);
    boolean updateCartItemQuantity(int cartItemId,int qty);
    boolean removeItemFromCart(int cartItemId);
    boolean clearCart(int cartId);
    List<CartItem> getCartItems(int cartId);
    double getCartTotal(int cartId);
}
