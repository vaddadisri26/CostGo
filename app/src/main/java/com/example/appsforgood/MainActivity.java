package com.example.appsforgood;

import android.content.Intent;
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

public void SubmitClick(View view) {

    // Parses user input for "Number of People" question to a double.
    TextInputEditText peopleEditText = findViewById(R.id.num_people_answer);
    double numPeople = Double.parseDouble(String.valueOf(peopleEditText.getText()));

    // Parses user input for "Weekly Food Budget" question to a double.
    TextInputEditText budgetEditText = findViewById(R.id.current_food_budget_answer);
    double numBudget = Double.parseDouble(String.valueOf(budgetEditText.getText()));

    // Parses user input for "Cost of Current Store" question to a double.
    TextInputEditText storeEditText = findViewById(R.id.store_price_range_answer);
    String store = storeEditText.getText().toString().trim();

    //Parses user input for "the current distance to grocery store" question to a double.
    TextInputEditText currentDistanceEditText = findViewById(R.id.current_grocery_distance_answer);
    double distancecurrent = Double.parseDouble(String.valueOf(currentDistanceEditText.getText()));

    //Parses user input for "the projected distance to the superstore" question to a double.
    TextInputEditText distancetosuperstoreEditText = findViewById(R.id.distance_to_superstore_answer);
    double distancetosuperstore = Double.parseDouble(String.valueOf(distancetosuperstoreEditText.getText()));


    TextInputEditText currentcostpergallonEditText = findViewById(R.id.current_cost_per_gallon_answer);
    double currentcostpergallon = Double.parseDouble(String.valueOf(distancetosuperstoreEditText.getText()));

    // Parses user input for "Current Cost of Gas per Gallon" question to a double.
    TextInputEditText gasCostEditText = findViewById(R.id.gas_per_gallon_answer);
    double numGasCost = Double.parseDouble(String.valueOf(gasCostEditText.getText()));

    // Parses user input for "Current Car Miles per Gallon" question to a double.
    TextInputEditText mpgEditText = findViewById(R.id.car_mpg_answer);
    double numMPG = Double.parseDouble(String.valueOf(mpgEditText.getText()));

    // Parses user input for "Number of Meals" question to a double.
    TextInputEditText mealsEditText = findViewById(R.id.num_meals_answer);
    double numMeals = Double.parseDouble(String.valueOf(mealsEditText.getText()));

    // Parses user input for "Frequency of Grocery Store Visits" question to a double.
    TextInputEditText visitFrequencyEditText = findViewById(R.id.grocery_store_visits_answer);
    double numVisitFrequency = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));

    // Parses user input for first subjective question to a double and clamps this value between 0 and 10.
    TextInputEditText subjectiveOneText = findViewById(R.id.subjective_1_answer);
    double numSubjectiveOne = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));
    numSubjectiveOne = numSubjectiveOne > 10 ? 10 : (numSubjectiveOne < 0 ? 0 : numSubjectiveOne);

    // Parses user input for second subjective question to a double and clamps this value between 0 and 10.
    TextInputEditText subjectiveTwoText = findViewById(R.id.subjective_2_answer);
    double numSubjectiveTwo = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));
    numSubjectiveTwo = numSubjectiveTwo > 10 ? 10 : (numSubjectiveTwo < 0 ? 0 : numSubjectiveTwo);

    // Parses user input for third subjective question to a double and clamps this value between 0 and 10.
    TextInputEditText subjectiveThreeText = findViewById(R.id.subjective_3_answer);
    double numSubjectiveThree = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));
    numSubjectiveThree = numSubjectiveThree > 10 ? 10 : (numSubjectiveThree < 0 ? 0 : numSubjectiveThree);

    // Parses user input for four subjective question to a double and clamps this value between 0 and 10.
    TextInputEditText subjectiveFourText = findViewById(R.id.subjective_4_answer);
    double numSubjectiveFour = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));
    numSubjectiveFour = numSubjectiveFour > 10 ? 10 : (numSubjectiveFour < 0 ? 0 : numSubjectiveFour);

    // Parses user input for five subjective question to a double and clamps this value between 0 and 10.
    TextInputEditText subjectiveFiveText = findViewById(R.id.subjective_5_answer);
    double numSubjectiveFive = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));
    numSubjectiveFive = numSubjectiveFive > 10 ? 10 : (numSubjectiveFive < 0 ? 0 : numSubjectiveFive);

    // Calculates the subjective index score using the previous five values.
    double subjective = (Math.pow(numSubjectiveOne, 3) + Math.pow(numSubjectiveTwo, 3) + Math.pow(numSubjectiveThree, 3) + Math.pow(numSubjectiveFour, 3)- Math.pow(numSubjectiveFive, 3))/4.0;
    double PaF=numBudget;
    double NP=numPeople;
    double NM=numMeals;
    double PoM=130;
    double carMPG=numMPG;
    double savings=0;
    double FrGV= numVisitFrequency;
    double CurG=currentcostpergallon;
    double SG= CurG-.1;
    double FrS= FrGV*.75;


    if(store.equals("expensive")){
        savings=.1;
    } else if (store.equals("average")) {
        savings=.07;
    } else{
        savings=.04;
    }
    if (PaF==0){
        PaF=NP*NM*3;
    }
    double SC=.02*PaF*(1 - savings);
    double justsavings=PaF * 52 * savings;
    double Totalscore=PoM+(2*distancetosuperstore/carMPG*SG*FrS)-(2*distancecurrent/carMPG*CurG*FrGV) - SC - savings + subjective/3;

    System.out.println("Your expected value is" + Totalscore + "!");
    }

    public void HomescreenClick(View view) {
            Intent intent = new Intent(MainActivity.this, Homescreen.class);
            startActivity(intent);
    }
}