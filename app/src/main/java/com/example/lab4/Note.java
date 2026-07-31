package com.example.lab4;

public class Note {
    private String title;
    public String createdData;
    private User user;
    private  String summary;


    //Method
    public void setCreatedData(){
        this.createdData = createdData ;
    }
    public String getTitle (){
        return title;
    }
    public  void setTitle (String title){
        this.title = title;
    }

    public void setUser(User user) {
        this.user = user;
    }
    public User getUser() {
        return user;
    }
    public String getSummary() {
        return summary;
    }
    public void setSummary(String summary){
        this.summary = summary;
    }
}
