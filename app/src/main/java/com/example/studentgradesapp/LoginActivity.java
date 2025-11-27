package com.example.studentgradesapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        final EditText studentIdText = findViewById(R.id.editText_student_id);
        final EditText passwordText = findViewById(R.id.editText_password);
        Button loginButton = findViewById(R.id.button_login);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String studentId = studentIdText.getText().toString();
                String password = passwordText.getText().toString();

                // 🔑 Simple Hardcoded Validation
                if (studentId.equals("20230679") && password.equals("pass123")) {
                    Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();

                    // Navigate to the Grades Activity
                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                    // Pass the student ID to the next activity
                    intent.putExtra("STUDENT_ID", studentId);
                    startActivity(intent);
                    finish(); // Close login screen
                } else {
                    Toast.makeText(LoginActivity.this, "Invalid ID or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}