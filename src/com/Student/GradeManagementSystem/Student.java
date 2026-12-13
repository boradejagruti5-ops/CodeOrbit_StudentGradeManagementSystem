package com.Student.GradeManagementSystem;

/**
 * Represents a student with personal details and academic marks.
 * Provides methods to access student information and calculate grades.
 */
public class Student {
    // Private fields to implement encapsulation.
   private String name;
    private double marks;

    // Initializes a student object with name and marks.
    public Student(String name ,double marks) {
        this.name = name;
        this.marks = marks;
    }

    // Returns the student's name.
    public String getName() {
        return name;
    }

    // Returns the student's marks.
    public double getMarks() {
        return marks;
    }

    // Updates the student's marks.
    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Determines the student's grade based on obtained marks.
     * Returns a grade between A+ and F.
     */
    public String getGrade(){
        if (marks>=90) return "A+";
        if (marks>=80) return "A";
        if (marks>=70) return "B";
        if (marks>=60) return "C";
        if (marks>=50) return "D";
        return "F";
    }
}
