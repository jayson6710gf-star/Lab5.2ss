package com.example.lab4.Model;

public class Note {
    private User user;
    private String title;
    private String content;
    public String createdData;
    //Method
    public void setUser(User user) {
        this.user = user;
    }
    public  void setTitle (String title){
        this.title = title;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
    public User getUser() {
        return user;
    }
    public String getTitle (){
        return title;
    }
    public String getSummary() {
        return "UserName : " + user.getUserName()
                + "\nTitle : " + getTitle()
                + "\nContent : " + getContent()
                + "\nDate : " + createdData;
    }
    public void setCreatedData(String createdData) {
        this.createdData = createdData;
    }
}
