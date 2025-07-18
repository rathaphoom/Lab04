package com.example.lab03;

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
    }

    public static void main(String[] args) {
        Note noteA = new Note();
        Note noteTonott = new Note();

        noteA.title = "Friendly";
        noteA.context = "My friend invited me to play a game.";
        noteA.datewrite = "18/07/2025";
        noteA.getsummary();
        noteTonott.title = "For NoT";
        noteTonott.context ="Hey nott you want to join party";
        noteTonott.datewrite = "15/05/2024";
        noteTonott.getsummary();

        User user1 = new User();
        User user2 = new User();

        user1.fullname = "john";
        user1.email = "smithcampus@gmail.com";
        user1.age = 34;
        user1.dateLogin = "05/01/2001";
        user1. Login();
        user1. print();
        user1.Logout();

        user2.fullname = "Tony";
        user2.email = "GruTTony@gmail.com";
        user2.age = 23;
        user2.dateLogin = "25/09/2020";
        user2. Login();
        user2. print();
        user2. Logout();

    }
}