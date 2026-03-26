package com.app.DAO;
import com.app.MODEL.User; import java.util.List;
public interface UserDAO {
    boolean registerUser(User u);
    User loginUser(String username,String password);
    User getUserById(int id);
    User getUserByUsername(String username);
    User getUserByEmail(String email);
    boolean updateUser(User u);
    boolean updatePassword(int id,String newPass);
    boolean deleteUser(int id);
    List<User> getAllUsers();
    boolean updateUserStatus(int id,boolean active);
}
