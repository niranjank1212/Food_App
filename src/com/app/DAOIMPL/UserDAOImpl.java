package com.app.DAOIMPL;
import com.app.DAO.UserDAO; import com.app.MODEL.User;
import com.app.UTILITY.*; import java.sql.*;  import java.util.*;
public class UserDAOImpl implements UserDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private User map(ResultSet rs) throws SQLException {
        User u=new User();
        u.setUserId(rs.getInt("user_id")); u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email")); u.setPassword(rs.getString("password"));
        u.setFullName(rs.getString("full_name")); u.setPhone(rs.getString("phone"));
        u.setAddress(rs.getString("address")); u.setCity(rs.getString("city"));
        u.setPincode(rs.getString("pincode")); u.setUserType(rs.getString("user_type"));
        u.setActive(rs.getBoolean("is_active")); u.setCreatedAt(rs.getTimestamp("created_at"));
        return u;
    }
    public boolean registerUser(User u){
        String sql="INSERT INTO users(username,email,password,full_name,phone,address,city,pincode,user_type) VALUES(?,?,?,?,?,?,?,?,?)";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setString(1,u.getUsername()); ps.setString(2,u.getEmail());
            ps.setString(3,PasswordUtil.hashPassword(u.getPassword()));
            ps.setString(4,u.getFullName()); ps.setString(5,u.getPhone());
            ps.setString(6,u.getAddress()); ps.setString(7,u.getCity());
            ps.setString(8,u.getPincode()); ps.setString(9,"CUSTOMER");
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public User loginUser(String username,String password){
        String sql="SELECT * FROM users WHERE (username=? OR email=?) AND password=? AND is_active=TRUE";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            String hashed=PasswordUtil.hashPassword(password);
            ps.setString(1,username); ps.setString(2,username); ps.setString(3,hashed);
            ResultSet rs=ps.executeQuery();
            if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public User getUserById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM users WHERE user_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery();
            if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public User getUserByUsername(String username){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM users WHERE username=?")){
            ps.setString(1,username); ResultSet rs=ps.executeQuery();
            if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public User getUserByEmail(String email){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM users WHERE email=?")){
            ps.setString(1,email); ResultSet rs=ps.executeQuery();
            if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public boolean updateUser(User u){
        String sql="UPDATE users SET full_name=?,phone=?,address=?,city=?,pincode=? WHERE user_id=?";
        try(PreparedStatement ps=conn().prepareStatement(sql)){
            ps.setString(1,u.getFullName()); ps.setString(2,u.getPhone());
            ps.setString(3,u.getAddress()); ps.setString(4,u.getCity());
            ps.setString(5,u.getPincode()); ps.setInt(6,u.getUserId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updatePassword(int id,String newPass){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE users SET password=? WHERE user_id=?")){
            ps.setString(1,PasswordUtil.hashPassword(newPass)); ps.setInt(2,id);
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean deleteUser(int id){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM users WHERE user_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public List<User> getAllUsers(){
        List<User> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM users ORDER BY created_at DESC")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
    public boolean updateUserStatus(int id,boolean active){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE users SET is_active=? WHERE user_id=?")){
            ps.setBoolean(1,active); ps.setInt(2,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
}
