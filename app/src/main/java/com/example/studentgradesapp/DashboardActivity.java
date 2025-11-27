package com.example.studentgradesapp; // Use your actual package name

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button viewGradesButton = findViewById(R.id.button_view_grades);
        TextView welcomeText = findViewById(R.id.textView_dashboard_welcome);

        // You can use the Student ID passed from the login screen to customize the message
        String studentId = getIntent().getStringExtra("STUDENT_ID");
        if (studentId != null) {
            welcomeText.setText("Welcome Back, " + studentId + "!");
        }

        viewGradesButton.setOnClickListener(v -> {
            // Navigate directly to the Grades Activity
            Intent intent = new Intent(DashboardActivity.this, GradesActivity.class);
            // We pass null for the subject filter since we want ALL grades
            intent.putExtra("SUBJECT_FILTER", (String) null);
            startActivity(intent);
        });
    }
}