package com.example.appsforgood;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.appsforgood.R;

import com.example.appsforgood.databinding.ActivityMainBinding;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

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


    // DO NOT UNCOMMENT THIS CODE
    // IT IS SUPPOSED TO PARSE USER INPUT AS INTEGERS BUT IS CURRENTLY BROKEN

public void SubmitClick(View view) {

    TextInputEditText peopleEditText = findViewById(R.id.num_people_answer);
    double numPeople = Double.parseDouble(String.valueOf(peopleEditText.getText()));

    TextInputEditText budgetEditText = findViewById(R.id.current_food_budget_answer);
    double numBudget = Double.parseDouble(String.valueOf(budgetEditText.getText()));

    TextInputEditText gasCostEditText = findViewById(R.id.gas_per_gallon_answer);
    double numGasCost = Double.parseDouble(String.valueOf(gasCostEditText.getText()));

    TextInputEditText mpgEditText = findViewById(R.id.car_mpg_answer);
    double numMPG = Double.parseDouble(String.valueOf(mpgEditText.getText()));

    TextInputEditText mealsEditText = findViewById(R.id.num_meals_answer);
    double numMeals = Double.parseDouble(String.valueOf(mealsEditText.getText()));

    TextInputEditText visitFrequencyEditText = findViewById(R.id.grocery_store_visits_answer);
    double numVisitFrequency = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));

    }
}