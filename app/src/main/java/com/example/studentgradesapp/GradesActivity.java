package com.example.studentgradesapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class GradesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grades);

        TextView welcomeText = findViewById(R.id.textView_welcome);
        ListView gradesListView = findViewById(R.id.listView_grades);

        // 1. Get the filter from the Intent (will be null for the simple dashboard)
        // NOTE: We don't use this filter here, but we will in a moment.
        String studentId = getIntent().getStringExtra("STUDENT_ID");
        String subjectFilter = getIntent().getStringExtra("SUBJECT_FILTER");

        // Update header text based on the filter (though the simple dashboard just shows ALL)
        welcomeText.setText("Your Full Grade Report");


        // 2. 📚 Hardcoded Grade Data
        // NOTE: To make the filtering work correctly later (if you change your mind),
        // it's best to include assignment details, but for now, we'll keep the original structure:
        List<Grade> allGrades = new ArrayList<>();
        allGrades.add(new Grade("Mobile Development (Java)", "A-", 92.5));
        allGrades.add(new Grade("Database Systems", "B+", 88.0));
        allGrades.add(new Grade("Calculus III", "C", 73.2));
        allGrades.add(new Grade("Ethics in Technology", "A", 95.0));

        // 3. Filtering Logic (Since the simple dashboard always means ALL grades)
        // We just use the full list since SUBJECT_FILTER is null from the simple dashboard.
        List<Grade> filteredGrades = allGrades;


        // 4. 🛠️ Use the Custom GradeAdapter
        GradeAdapter adapter = new GradeAdapter(
                this,
                R.layout.list_item_grade, // Ensure this points to your custom list item XML
                filteredGrades // Pass the full list of grades
        );

        gradesListView.setAdapter(adapter);
    }
}