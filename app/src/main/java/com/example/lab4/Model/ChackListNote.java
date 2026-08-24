package com.example.lab4.Model;

public class ChackListNote extends Note {
    public String item;
    public String setItem() {
        this.item = item;
        return "Null";
    }
    public String getSummary() {
        System.out.println(" Item : " + item);
        return item;
    }
}
