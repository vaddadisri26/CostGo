package com.example.appsforgood;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import java.util.logging.Logger;

public class MainActivity extends AppCompatActivity {

    SharedPreferences prefs;
    TextInputEditText peopleEditText;
    public static final String People = "people";
    TextInputEditText budgetEditText;
    public static final String Budget = "budget";
    TextInputEditText storeEditText;
    public static final String Store = "store";
    TextInputEditText currentDistanceEditText;
    public static final String DistanceGrocery = "distance_grocery";
    TextInputEditText distancetosuperstoreEditText;
    public static final String DistanceSuperstore = "distance_superstore";
    TextInputEditText gasCostEditText;
    public static final String GasCost = "gas_cost";
    TextInputEditText mpgEditText;
    public static final String MPG = "mpg";
    TextInputEditText mealsEditText;
    public static final String Meals = "meals";
    TextInputEditText visitFrequencyEditText;
    public static final String VisitFrequency = "visit_frequency";
    TextInputEditText subjectiveOneText;
    public static final String SubjectiveOne = "subjective_one";
    TextInputEditText subjectiveTwoText;
    public static final String SubjectiveTwo = "subjective_two";
    TextInputEditText subjectiveThreeText;
    public static final String SubjectiveThree = "subjective_three";
    TextInputEditText subjectiveFourText;
    public static final String SubjectiveFour = "subjective_four";
    TextInputEditText subjectiveFiveText;
    public static final String SubjectiveFive = "subjective_five";
    public static double Totalscore = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("Preferences", Context.MODE_PRIVATE);

        // Initializes EditTexts with XML ids.
        peopleEditText = findViewById(R.id.num_people_answer);
        budgetEditText = findViewById(R.id.current_food_budget_answer);
        storeEditText = findViewById(R.id.store_price_range_answer);
        currentDistanceEditText = findViewById(R.id.current_grocery_distance_answer);
        distancetosuperstoreEditText = findViewById(R.id.distance_to_superstore_answer);
        gasCostEditText = findViewById(R.id.gas_per_gallon_answer);
        mpgEditText = findViewById(R.id.car_mpg_answer);
        mealsEditText = findViewById(R.id.num_meals_answer);
        visitFrequencyEditText = findViewById(R.id.grocery_store_visits_answer);
        subjectiveOneText = findViewById(R.id.subjective_1_answer);
        subjectiveTwoText = findViewById(R.id.subjective_2_answer);
        subjectiveThreeText = findViewById(R.id.subjective_3_answer);
        subjectiveFourText = findViewById(R.id.subjective_4_answer);
        subjectiveFiveText = findViewById(R.id.subjective_5_answer);

        // The code below sets the editable text String values to whatever was previously entered and saved by the user (or a default value of 0/Average if nothing was previously saved).
        if (prefs.contains(People)) {
            peopleEditText.setText(prefs.getString(People, "0"));
        }
        if (prefs.contains(Budget)) {
            budgetEditText.setText(prefs.getString(Budget, "0"));
        }
        if (prefs.contains(Store)) {
            storeEditText.setText(prefs.getString(Store, "Average"));
        }
        if (prefs.contains(DistanceGrocery)) {
            currentDistanceEditText.setText(prefs.getString(DistanceGrocery, "0"));
        }
        if (prefs.contains(DistanceSuperstore)) {
            distancetosuperstoreEditText.setText(prefs.getString(DistanceSuperstore, "0"));
        }
        if (prefs.contains(GasCost)) {
            gasCostEditText.setText(prefs.getString(GasCost, "0"));
        }
        if (prefs.contains(MPG)) {
            mpgEditText.setText(prefs.getString(MPG, "0"));
        }
        if (prefs.contains(Meals)) {
            mealsEditText.setText(prefs.getString(Meals, "0"));
        }
        if (prefs.contains(VisitFrequency)) {
            visitFrequencyEditText.setText(prefs.getString(VisitFrequency, "0"));
        }
        if (prefs.contains(SubjectiveOne)) {
            subjectiveOneText.setText(prefs.getString(SubjectiveOne, "0"));
        }
        if (prefs.contains(SubjectiveTwo)) {
            subjectiveTwoText.setText(prefs.getString(SubjectiveTwo, "0"));
        }
        if (prefs.contains(SubjectiveThree)) {
            subjectiveThreeText.setText(prefs.getString(SubjectiveThree, "0"));
        }
        if (prefs.contains(SubjectiveFour)) {
            subjectiveFourText.setText(prefs.getString(SubjectiveFour, "0"));
        }
        if (prefs.contains(SubjectiveFive)) {
            subjectiveFiveText.setText(prefs.getString(SubjectiveFive, "0"));
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

// Saves user input values by adding them to a SharedPreferences Editor and doing editor.apply()
// Now, when a user exits the app or clicks on back/submit, the app will automatically save user input and re-populate the editable text with the user's previous answers on re-entering this view.
private void Save() {

    SharedPreferences.Editor editor = prefs.edit();

    String numPeople = String.valueOf(peopleEditText.getText());
    editor.putString(People, numPeople);

    String numBudget = String.valueOf(budgetEditText.getText());
    editor.putString(Budget, numBudget);

    String store = Objects.requireNonNull(storeEditText.getText()).toString().trim();
    editor.putString(Store, store);

    String distancecurrent = String.valueOf(currentDistanceEditText.getText());
    editor.putString(DistanceGrocery, distancecurrent);

    String distancetosuperstore = String.valueOf(distancetosuperstoreEditText.getText());
    editor.putString(DistanceSuperstore, distancetosuperstore);

    String numGasCost = String.valueOf(gasCostEditText.getText());
    editor.putString(GasCost, numGasCost);

    String numMPG = String.valueOf(mpgEditText.getText());
    editor.putString(MPG, numMPG);

    String numMeals = String.valueOf(mealsEditText.getText());
    editor.putString(Meals, numMeals);

    String numVisitFrequency = String.valueOf(visitFrequencyEditText.getText());
    editor.putString(VisitFrequency, numVisitFrequency);

    String numSubjectiveOne = String.valueOf(subjectiveOneText.getText());
    editor.putString(SubjectiveOne, numSubjectiveOne);

    String numSubjectiveTwo = String.valueOf(subjectiveTwoText.getText());
    editor.putString(SubjectiveTwo, numSubjectiveTwo);

    String numSubjectiveThree = String.valueOf(subjectiveThreeText.getText());
    editor.putString(SubjectiveThree, numSubjectiveThree);

    String numSubjectiveFour = String.valueOf(subjectiveFourText.getText());
    editor.putString(SubjectiveFour, numSubjectiveFour);

    String numSubjectiveFive = String.valueOf(subjectiveFiveText.getText());
    editor.putString(SubjectiveFive, numSubjectiveFive);

    editor.apply();

}

public void SaveClick(View view) {
        Save();
}

/*
Firstly, the model saves all the user input data using SharedPreferences.
Secondly, this method parses user input to double/Strings which are then converted to numerical values that are used for the model.
The model is explained below.
 */
public void SubmitClick(View view) {

    Save();

    // Parses user input for "Number of People" question to a double.
    double numPeople = Double.parseDouble(String.valueOf(peopleEditText.getText()));

    // Parses user input for "Weekly Food Budget" question to a double.
    double numBudget = Double.parseDouble(String.valueOf(budgetEditText.getText()));

    // Parses user input for "Cost of Current Store" question to a double.
    String store = Objects.requireNonNull(storeEditText.getText()).toString().trim();

    //Parses user input for "the current distance to grocery store" question to a double.
    double distancecurrent = Double.parseDouble(String.valueOf(currentDistanceEditText.getText()));

    //Parses user input for "the projected distance to the superstore" question to a double.
    double distancetosuperstore = Double.parseDouble(String.valueOf(distancetosuperstoreEditText.getText()));

    // Parses user input for "Current Cost of Gas per Gallon" question to a double.
    double numGasCost = Double.parseDouble(String.valueOf(gasCostEditText.getText()));

    // Parses user input for "Current Car Miles per Gallon" question to a double.
    double numMPG = Double.parseDouble(String.valueOf(mpgEditText.getText()));

    // Parses user input for "Number of Meals" question to a double.
    double numMeals = Double.parseDouble(String.valueOf(mealsEditText.getText()));

    // Parses user input for "Frequency of Grocery Store Visits" question to a double.
    double numVisitFrequency = Double.parseDouble(String.valueOf(visitFrequencyEditText.getText()));

    // Parses user input for first subjective question to a double and clamps this value between 0 and 10.
    double numSubjectiveOne = Double.parseDouble(String.valueOf(subjectiveOneText.getText()));
    numSubjectiveOne = numSubjectiveOne > 10 ? 10 : (numSubjectiveOne < 0 ? 0 : numSubjectiveOne);

    // Parses user input for second subjective question to a double and clamps this value between 0 and 10.
    double numSubjectiveTwo = Double.parseDouble(String.valueOf(subjectiveTwoText.getText()));
    numSubjectiveTwo = numSubjectiveTwo > 10 ? 10 : (numSubjectiveTwo < 0 ? 0 : numSubjectiveTwo);

    // Parses user input for third subjective question to a double and clamps this value between 0 and 10.
    double numSubjectiveThree = Double.parseDouble(String.valueOf(subjectiveThreeText.getText()));
    numSubjectiveThree = numSubjectiveThree > 10 ? 10 : (numSubjectiveThree < 0 ? 0 : numSubjectiveThree);

    // Parses user input for four subjective question to a double and clamps this value between 0 and 10.
    double numSubjectiveFour = Double.parseDouble(String.valueOf(subjectiveFourText.getText()));
    numSubjectiveFour = numSubjectiveFour > 10 ? 10 : (numSubjectiveFour < 0 ? 0 : numSubjectiveFour);

    // Parses user input for five subjective question to a double and clamps this value between 0 and 10.
    double numSubjectiveFive = Double.parseDouble(String.valueOf(subjectiveFiveText.getText()));
    numSubjectiveFive = numSubjectiveFive > 10 ? 10 : (numSubjectiveFive < 0 ? 0 : numSubjectiveFive);

    // Calculates the subjective index score using the previous five values.
    double subjective = (Math.pow(numSubjectiveOne, 3) + Math.pow(numSubjectiveTwo, 3) + Math.pow(numSubjectiveThree, 3) + Math.pow(numSubjectiveFour, 3)- Math.pow(numSubjectiveFive, 3))/5.0;
    double PaF=numBudget;
    double NP=numPeople;
    double NM=numMeals;
    double PoM=130;
    double carMPG = numMPG == 0 ? 25 : numMPG;
    double savings=0;
    double FrGV= numVisitFrequency;
    double CurG=numGasCost;
    double SG= CurG-.1;
    double FrS= FrGV*.75;


    // Uses user input data regarding cost of store to calculate percentage savings.
    if(store.equalsIgnoreCase("expensive")){
        savings=.1;
    } else if (store.equalsIgnoreCase("average")) {
        savings=.07;
    } else{
        savings=.04;
    }
    if (PaF==0){
        PaF=NP*NM*6*7;
    }

    // Calculates total score, which is then passed to the user in ResultActivity, alongside a blurb that provides a recommendation for the user.
    double SC=.02*PaF*(1 - savings)*52;
    double justsavings=PaF * 52 * savings;
    Totalscore=PoM+(2*distancetosuperstore/carMPG*SG*FrS)-(2*distancecurrent/carMPG*CurG*FrGV) - SC - justsavings + subjective;

    // Log result
    Log.i("Return Message", "Your expected value is " + Totalscore + "!");

// Start ResultActivity and pass the score
    Intent intent = new Intent(MainActivity.this, ResultActivity.class);
    startActivity(intent);
    }

    public static double getTotalscore() {
        return Totalscore;
    }

    // Switches to the homescreen, saves the user input first.
    public void HomescreenClick(View view) {
        Save();
        Intent intent = new Intent(MainActivity.this, Homescreen.class);
        startActivity(intent);
    }

}