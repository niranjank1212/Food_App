package com.app.MODEL;
public class Category {
    private int categoryId; private String categoryName,description,imageUrl; private boolean isActive;
    public Category(){}
    public int getCategoryId(){return categoryId;} public void setCategoryId(int v){categoryId=v;}
    public String getCategoryName(){return categoryName;} public void setCategoryName(String v){categoryName=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public boolean isActive(){return isActive;} public void setActive(boolean v){isActive=v;}
}
