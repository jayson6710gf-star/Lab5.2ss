package com.example.lab4;

public class TextNote extends Note{
    public String content;
    public TextNote() {
    }
    //method
    void  getSummary(){
        System.out.println(getTitle()+";"+content+":"+createdData+":");
    }
}
