package com.app.MODEL;
import java.sql.Timestamp;
public class User {
    private int userId; private String username,email,password,fullName,phone,address,city,pincode,userType;
    private boolean isActive; private Timestamp createdAt,updatedAt;
    public User(){}
    public int getUserId(){return userId;} public void setUserId(int v){userId=v;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public String getCity(){return city;} public void setCity(String v){city=v;}
    public String getPincode(){return pincode;} public void setPincode(String v){pincode=v;}
    public String getUserType(){return userType;} public void setUserType(String v){userType=v;}
    public boolean isActive(){return isActive;} public void setActive(boolean v){isActive=v;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp v){createdAt=v;}
    public Timestamp getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Timestamp v){updatedAt=v;}
}
