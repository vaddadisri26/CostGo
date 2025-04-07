package com.example.appsforgood;

import android.os.Bundle;
import android.widget.EditText;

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

    /*
    * DO NOT UNCOMMENT THIS CODE
    * IT IS SUPPOSED TO PARSE USER INPUT AS INTEGERS BUT IS CURRENTLY BROKEN

    EditText peopleEditText = findViewById(R.id.num_people_answer);
    String peopleText = peopleEditText.getText().toString();
    int numPeople = Integer.parseInt(peopleText);
    EditText budgetEditText = findViewById(R.id.current_food_budget_answer);
    String budgetText = peopleEditText.getText().toString();
    int numBudget = Integer.parseInt(budgetText);
    EditText gasCostEditText = findViewById(R.id.gas_per_gallon_answer);
    String gasCostText = peopleEditText.getText().toString();
    int numGasCost = Integer.parseInt(gasCostText);
    EditText mpgEditText = findViewById(R.id.car_mpg_answer);
    String mpgText = peopleEditText.getText().toString();

    int numMPG = Integer.parseInt(mpgText);
    EditText mealsEditText = findViewById(R.id.num_meals_answer);
    String mealsText = peopleEditText.getText().toString();
    int numMeals = Integer.parseInt(mealsText);
    EditText visitFrequencyEditText = findViewById(R.id.grocery_store_visits_answer);
    String visitFrequencyText = peopleEditText.getText().toString();
    int numVisitFrequency = Integer.parseInt(visitFrequencyText);
     */

}