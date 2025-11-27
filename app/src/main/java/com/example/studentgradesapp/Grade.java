package com.example.studentgradesapp;

public class Grade {
    private String courseName;
    private String letterGrade;
    private double scorePercentage;

    public Grade(String courseName, String letterGrade, double scorePercentage) {
        this.courseName = courseName;
        this.letterGrade = letterGrade;
        this.scorePercentage = scorePercentage;
    }

    // Getters for all fields (Android Studio can generate these automatically)
    public String getCourseName() {
        return courseName;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    public double getScorePercentage() {
        return scorePercentage;
    }
}
