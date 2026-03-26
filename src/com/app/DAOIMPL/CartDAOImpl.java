package com.app.DAOIMPL;
import com.app.DAO.CartDAO; import com.app.MODEL.*; import com.app.UTILITY.DBConnection;
import java.sql.*; import java.util.*;
public class CartDAOImpl implements CartDAO {
    private Connection conn(){return DBConnection.getConnection();}
    public int createCart(int userId){
        try(PreparedStatement ps=conn().prepareStatement("INSERT INTO cart(user_id) VALUES(?)",Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,userId); ps.executeUpdate();
            ResultSet rs=ps.getGeneratedKeys(); if(rs.next()) return rs.getInt(1);
        }catch(SQLException e){e.printStackTrace();}
        return 0;
    }
    public Cart getCartByUserId(int userId){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM cart WHERE user_id=?")){
            ps.setInt(1,userId); ResultSet rs=ps.executeQuery();
            if(rs.next()){
                Cart c=new Cart(); c.setCartId(rs.getInt("cart_id")); c.setUserId(userId);
                c.setCartItems(getCartItems(c.getCartId())); return c;
            }
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public Cart getCartById(int cartId){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM cart WHERE cart_id=?")){
            ps.setInt(1,cartId); ResultSet rs=ps.executeQuery();
            if(rs.next()){
                Cart c=new Cart(); c.setCartId(cartId); c.setUserId(rs.getInt("user_id"));
                c.setCartItems(getCartItems(cartId)); return c;
            }
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public boolean addItemToCart(int cartId,int itemId,int qty,double price){
        try{
            PreparedStatement chk=conn().prepareStatement("SELECT cart_item_id,quantity FROM cart_items WHERE cart_id=? AND item_id=?");
            chk.setInt(1,cartId); chk.setInt(2,itemId); ResultSet rs=chk.executeQuery();
            if(rs.next()){
                int newQty=rs.getInt("quantity")+qty; int cid=rs.getInt("cart_item_id");
                return updateCartItemQuantity(cid,newQty);
            }
            PreparedStatement ps=conn().prepareStatement("INSERT INTO cart_items(cart_id,item_id,quantity,price) VALUES(?,?,?,?)");
            ps.setInt(1,cartId); ps.setInt(2,itemId); ps.setInt(3,qty); ps.setDouble(4,price);
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updateCartItemQuantity(int cartItemId,int qty){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE cart_items SET quantity=? WHERE cart_item_id=?")){
            ps.setInt(1,qty); ps.setInt(2,cartItemId); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean removeItemFromCart(int cartItemId){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM cart_items WHERE cart_item_id=?")){
            ps.setInt(1,cartItemId); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean clearCart(int cartId){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM cart_items WHERE cart_id=?")){
            ps.setInt(1,cartId); return ps.executeUpdate()>=0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public List<CartItem> getCartItems(int cartId){
        List<CartItem> list=new ArrayList<>();
        String sql="SELECT ci.*,mi.item_name,mi.image_url FROM cart_items ci JOIN menu_items mi ON ci.item_id=mi.item_id WHERE ci.cart_id=?";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setInt(1,cartId); ResultSet rs=ps.executeQuery();
            while(rs.next()){
                CartItem ci=new CartItem();
                ci.setCartItemId(rs.getInt("cart_item_id")); ci.setCartId(cartId);
                ci.setItemId(rs.getInt("item_id")); ci.setQuantity(rs.getInt("quantity"));
                ci.setPrice(rs.getDouble("price"));
                MenuItem mi=new MenuItem(); mi.setItemName(rs.getString("item_name"));
                mi.setImageUrl(rs.getString("image_url")); ci.setMenuItem(mi);
                list.add(ci);
            }
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public double getCartTotal(int cartId){
        try(PreparedStatement ps=conn().prepareStatement("SELECT SUM(price*quantity) FROM cart_items WHERE cart_id=?")){
            ps.setInt(1,cartId); ResultSet rs=ps.executeQuery(); if(rs.next()) return rs.getDouble(1);
        }catch(SQLException e){e.printStackTrace();}
        return 0.0;
    }
}
