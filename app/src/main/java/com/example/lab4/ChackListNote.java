package com.example.lab4;

public class ChackListNote extends Note{
    public String item;
    public ChackListNote() {

    }
    public void addItem(String item) {
        this.item = item;
    }
    @Override
    public void getSummary() {
        System.out.println("Title : " + getTitle() + " Date : " + createdData + " Item : " + item);
    }
}
