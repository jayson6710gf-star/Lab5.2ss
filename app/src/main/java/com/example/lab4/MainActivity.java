package com.example.lab4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextNote note1 = new TextNote();
        note1.setTitle("ProJect4");
        note1.createdData = "23/07/2026";
        note1.content = " Class ";
        note1.getSummary();
        ChackListNote list1 = new ChackListNote();
        list1.setTitle("ProJect4");
        list1.createdData = "23/07/2026";
        list1.addItem("Program");
        list1.getSummary();
        UserName user1 = new UserName();
        user1.id = "6812247040";
        user1.name = "JIRIN";
        user1.password = "12345689";
        user1.Address = "156 หมู่ที่ 5 ถนน เลี่ยงเมืองพิษณุโลก พลายชุมพล อำเภอเมืองพิษณุโลก พิษณุโลก 65000";
        user1.method();
    }
}