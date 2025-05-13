package com.example.appsforgood;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Homescreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_homescreen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Switches view to the Membership screen (user input screen)
    public void MembershipClick(View view) {
        Intent intent = new Intent(Homescreen.this, MainActivity.class);
        startActivity(intent);
    }

    // Switches view to the Result screen (screen where the user gets provided their score and the recommendation blurb).
    public void ResultClick(View view) {
        Intent intent = new Intent(Homescreen.this, ResultActivity.class);
        startActivity(intent);
    }

    // Switches view to the CostcoWebView, however this page currently has some bugs that are being fixed.
    public void CostCoClick(View view) {
        Intent intent = new Intent(Homescreen.this, costcoWebView.class);
        startActivity(intent);
    }


}