package com.app.MODEL;
import java.sql.Timestamp;
public class Admin {
    private int adminId; private String username,email,password,fullName,role;
    private boolean isActive; private Timestamp createdAt;
    public Admin(){}
    public int getAdminId(){return adminId;} public void setAdminId(int v){adminId=v;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
    public boolean isActive(){return isActive;} public void setActive(boolean v){isActive=v;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp v){createdAt=v;}
}
