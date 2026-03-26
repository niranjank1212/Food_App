package com.app.MODEL;
import java.sql.Time; import java.sql.Timestamp;
public class Restaurant {
    private int restaurantId;
    private String name,description,cuisineType,address,city,pincode,phone,email,imageUrl,deliveryTime;
    private double rating; private boolean isActive;
    private Time openingTime,closingTime; private Timestamp createdAt,updatedAt;
    public Restaurant(){}
    public int getRestaurantId(){return restaurantId;} public void setRestaurantId(int v){restaurantId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getCuisineType(){return cuisineType;} public void setCuisineType(String v){cuisineType=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public String getCity(){return city;} public void setCity(String v){city=v;}
    public String getPincode(){return pincode;} public void setPincode(String v){pincode=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public double getRating(){return rating;} public void setRating(double v){rating=v;}
    public String getDeliveryTime(){return deliveryTime;} public void setDeliveryTime(String v){deliveryTime=v;}
    public boolean isActive(){return isActive;} public void setActive(boolean v){isActive=v;}
    public Time getOpeningTime(){return openingTime;} public void setOpeningTime(Time v){openingTime=v;}
    public Time getClosingTime(){return closingTime;} public void setClosingTime(Time v){closingTime=v;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp v){createdAt=v;}
    public Timestamp getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Timestamp v){updatedAt=v;}
}
