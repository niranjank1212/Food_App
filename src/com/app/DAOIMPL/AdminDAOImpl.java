package com.app.DAOIMPL;
import com.app.DAO.AdminDAO; import com.app.MODEL.Admin;
import com.app.UTILITY.DBConnection; import java.sql.*; import java.util.*;
public class AdminDAOImpl implements AdminDAO {
    private Connection conn(){return DBConnection.getConnection();}
    private Admin map(ResultSet rs) throws SQLException {
        Admin a=new Admin();
        a.setAdminId(rs.getInt("admin_id")); a.setUsername(rs.getString("username"));
        a.setEmail(rs.getString("email")); a.setPassword(rs.getString("password"));
        a.setFullName(rs.getString("full_name")); a.setRole(rs.getString("role"));
        a.setActive(rs.getBoolean("is_active")); a.setCreatedAt(rs.getTimestamp("created_at"));
        return a;
    }
    public Admin loginAdmin(String username,String password){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM admins WHERE username=? AND password=? AND is_active=TRUE")){
            ps.setString(1,username); ps.setString(2,password);
            ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public Admin getAdminById(int id){
        try(PreparedStatement ps=conn().prepareStatement("SELECT * FROM admins WHERE admin_id=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery(); if(rs.next()) return map(rs);
        }catch(SQLException e){e.printStackTrace();}
        return null;
    }
    public boolean createAdmin(Admin a){
        try(PreparedStatement ps=conn().prepareStatement("INSERT INTO admins(username,email,password,full_name,role) VALUES(?,?,?,?,?)")){
            ps.setString(1,a.getUsername()); ps.setString(2,a.getEmail());
            ps.setString(3,a.getPassword()); ps.setString(4,a.getFullName()); ps.setString(5,a.getRole());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean updateAdmin(Admin a){
        try(PreparedStatement ps=conn().prepareStatement("UPDATE admins SET full_name=?,email=? WHERE admin_id=?")){
            ps.setString(1,a.getFullName()); ps.setString(2,a.getEmail()); ps.setInt(3,a.getAdminId());
            return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public boolean deleteAdmin(int id){
        try(PreparedStatement ps=conn().prepareStatement("DELETE FROM admins WHERE admin_id=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){e.printStackTrace();return false;}
    }
    public List<Admin> getAllAdmins(){
        List<Admin> list=new ArrayList<>();
        try(Statement st=conn().createStatement();ResultSet rs=st.executeQuery("SELECT * FROM admins")){
            while(rs.next()) list.add(map(rs));
        }catch(SQLException e){e.printStackTrace();}
        return list;
    }
}
