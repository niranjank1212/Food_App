package com.app.DAO;
import com.app.MODEL.Admin; import java.util.List;
public interface AdminDAO {
    Admin loginAdmin(String username,String password);
    Admin getAdminById(int id);
    boolean createAdmin(Admin a);
    boolean updateAdmin(Admin a);
    boolean deleteAdmin(int id);
    List<Admin> getAllAdmins();
}
