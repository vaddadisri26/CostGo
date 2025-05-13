package com.example.appsforgood;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Get score from Intent
        double totalScore = getIntent().getDoubleExtra("TOTAL_SCORE", 0);

        // Display the score
        TextView scoreTextView = findViewById(R.id.total_score_text);
        scoreTextView.setText("Your expected value is " + -totalScore + "!");

        // Editable text box for user feedback or notes
        EditText notesEditText = findViewById(R.id.notes_edit_text);
        if(totalScore<-300) {
            notesEditText.setText("The algorithm strongly recommeds that you acquire an Executive Costco Membership at this location, as the membership would likely save you over $300 a year. " +
                    "Unless you have a significant issue with buying a membership, doing so will be a very fruitful decision for you.");
        } else if (totalScore<0) {
            notesEditText.setText("The algorithm recommeds that you acquire an Executive Costco Membership at this location, as the membership would likely save you between $0 and $300 a year. " +
                    "Unless you have a specific issue with buying a membership not included in the algorithm, acquiring a membership seems to be a reasonable decision.");
        }else if (totalScore<150) {
            notesEditText.setText("The algorithm doesn't recommend that you acquire an Executive Costco Membership at this location, as the membership would likely cost you between $0 and $150 a year. " +
                    "Unless you see a specific benefit in acquiring a membership not included in the algorithm, not buying a membership seems to be a reasonable decision.");
        }else{
            notesEditText.setText("The algorithm strongly recommends that you don't acquire an Executive Costco Membership at this location, as the membership would likely cost you over $150 a year. " +
                    "Unless you see a very significant specific benefit in acquiring a membership not included in the algorithm, not buying a membership seems to be the best decision.");
        }
    }
}

