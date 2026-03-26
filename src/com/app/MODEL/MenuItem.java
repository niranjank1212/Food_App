package com.app.MODEL;
import java.sql.Timestamp;
public class MenuItem {
    private int itemId,restaurantId,categoryId;
    private String itemName,description,imageUrl;
    private double price,discountPercentage,rating;
    private boolean isVegetarian,isAvailable; private Timestamp createdAt;
    public MenuItem(){}
    public int getItemId(){return itemId;} public void setItemId(int v){itemId=v;}
    public int getRestaurantId(){return restaurantId;} public void setRestaurantId(int v){restaurantId=v;}
    public int getCategoryId(){return categoryId;} public void setCategoryId(int v){categoryId=v;}
    public String getItemName(){return itemName;} public void setItemName(String v){itemName=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public double getPrice(){return price;} public void setPrice(double v){price=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public boolean isVegetarian(){return isVegetarian;} public void setVegetarian(boolean v){isVegetarian=v;}
    public boolean isAvailable(){return isAvailable;} public void setAvailable(boolean v){isAvailable=v;}
    public double getDiscountPercentage(){return discountPercentage;} public void setDiscountPercentage(double v){discountPercentage=v;}
    public double getRating(){return rating;} public void setRating(double v){rating=v;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp v){createdAt=v;}
    public double getDiscountedPrice(){return discountPercentage>0?price-(price*discountPercentage/100):price;}
}
