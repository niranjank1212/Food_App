package com.app.MODEL;
import java.sql.Timestamp;
public class DeliveryTracking {
    private int trackingId,orderId,estimatedTime;
    private String status,location,notes;
    private double latitude,longitude; private Timestamp updatedAt;
    public DeliveryTracking(){}
    public int getTrackingId(){return trackingId;} public void setTrackingId(int v){trackingId=v;}
    public int getOrderId(){return orderId;} public void setOrderId(int v){orderId=v;}
    public int getEstimatedTime(){return estimatedTime;} public void setEstimatedTime(int v){estimatedTime=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public String getLocation(){return location;} public void setLocation(String v){location=v;}
    public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
    public double getLatitude(){return latitude;} public void setLatitude(double v){latitude=v;}
    public double getLongitude(){return longitude;} public void setLongitude(double v){longitude=v;}
    public Timestamp getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Timestamp v){updatedAt=v;}
}
