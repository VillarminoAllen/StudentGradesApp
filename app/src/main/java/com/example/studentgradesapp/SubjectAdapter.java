package com.example.studentgradesapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class SubjectAdapter extends ArrayAdapter<String> {

    private final Context mContext;
    private final List<String> subjects;

    public SubjectAdapter(@NonNull Context context, @NonNull List<String> subjects) {
        super(context, 0, subjects);
        this.mContext = context;
        this.subjects = subjects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.list_item_subject, parent, false);
        }

        final String subjectName = subjects.get(position);

        TextView subjectTextView = convertView.findViewById(R.id.text_subject_name);
        Button viewGradeButton = convertView.findViewById(R.id.button_view_grade);

        subjectTextView.setText(subjectName);

        // Handle the button click
        viewGradeButton.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, GradesActivity.class);
            // 🔑 IMPORTANT: Pass the selected subject name to the GradesActivity
            intent.putExtra("SUBJECT_FILTER", subjectName);
            mContext.startActivity(intent);
        });

        return convertView;
    }
}
