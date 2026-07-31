package com.example.lab4;

public class TextNote extends Note{
    public String content;
    public void setContent(String content) {
        this.content = content;
    }
    public String getContent(){
        return content;
    }
    //method
    public String getSummary(){
        System.out.println(getTitle()+";"+content+":"+createdData+":");
        return getTitle()+";"+content+":"+createdData+":";
    }
}
