package com.example.studentgradesapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class GradeAdapter extends ArrayAdapter<Grade> {

    private Context mContext;
    private int mResource;

    public GradeAdapter(@NonNull Context context, int resource, @NonNull List<Grade> objects) {
        super(context, resource, objects);
        this.mContext = context;
        this.mResource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        Grade grade = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(mResource, parent, false);
        }

        // 3. Look up views within the item layout
        TextView courseName = convertView.findViewById(R.id.text_course_name);
        TextView letterGrade = convertView.findViewById(R.id.text_letter_grade);
        TextView percentage = convertView.findViewById(R.id.text_percentage);

        // 4. Populate the data into the template view using the data object
        if (grade != null) {
            courseName.setText(grade.getCourseName());
            letterGrade.setText(grade.getLetterGrade());
            percentage.setText(String.format("%.1f%%", grade.getScorePercentage()));

            // Get the Context's resources to retrieve colors
            int gradeColor;
            if (grade.getScorePercentage() >= 70.0) { // Assuming 70% is passing
                gradeColor = mContext.getResources().getColor(R.color.grade_pass);
            } else {
                gradeColor = mContext.getResources().getColor(R.color.grade_fail);
            }
            letterGrade.setTextColor(gradeColor);
        }

        // Return the completed view to render on screen
        return convertView;
    }
}
