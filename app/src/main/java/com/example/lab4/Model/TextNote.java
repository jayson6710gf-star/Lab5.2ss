package com.example.lab4.Model;

public class TextNote extends Note {
    private String content;
    public void setContent(String content) {
        this.content = content;
    }
    public String getContent(){
        return content;
    }
    //method
    public String getSummary() {
        return "User Name : " + getUser().getUserName()
                + "\nTitle : " + getTitle()
                + "\nContent : " + getContent()
                + "\nCreated Date : " + createdData;
    }
    public void setCreatedDate(String createdDate) {
        this.createdData = createdDate;
    }
}
