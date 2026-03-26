package com.app.MODEL;
import java.sql.Timestamp;
public class Review {
    private int reviewId,userId,restaurantId,orderId,rating;
    private String reviewText; private Timestamp createdAt; private User user;
    public Review(){}
    public int getReviewId(){return reviewId;} public void setReviewId(int v){reviewId=v;}
    public int getUserId(){return userId;} public void setUserId(int v){userId=v;}
    public int getRestaurantId(){return restaurantId;} public void setRestaurantId(int v){restaurantId=v;}
    public int getOrderId(){return orderId;} public void setOrderId(int v){orderId=v;}
    public int getRating(){return rating;} public void setRating(int v){rating=v;}
    public String getReviewText(){return reviewText;} public void setReviewText(String v){reviewText=v;}
    public Timestamp getCreatedAt(){return createdAt;} public void setCreatedAt(Timestamp v){createdAt=v;}
    public User getUser(){return user;} public void setUser(User v){user=v;}
}
