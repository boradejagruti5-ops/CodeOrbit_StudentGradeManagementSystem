package com.Student.GradeManagementSystem;

import java.util.ArrayList;

/**
 * Responsible for displaying student records and summary reports.
 * Formats student information into readable console tables.
 */
public class ReportPrinter {
    /**
     * Displays all students in a formatted table.
     * Includes student name, marks and calculated grade.
     */
    public void printTable(ArrayList<Student> students){
        System.out.println();
        System.out.printf("%-4s %-20s %8s %7s%n","No.","Name","Marks","Grade");
        System.out.println("-----------------------------------------");
        // Iterate through the student list and display records.
        for (int i = 0; i<students.size();i++){
            Student s = students.get(i);
            System.out.printf("%-4s %-20s %8.2f %7s%n",i+1,s.getName(),s.getMarks(),s.getGrade());
        }
    }
    /**
     * Generates a summary report containing:
     * Total students, average marks, highest marks and lowest marks.
     */
    public void printReport(StudentManager manager){
        // Check whether student records are available.
        if(manager.isEmpty()){
            System.out.println("No data available. Add students first.");
            return;
        }
        // Retrieve the students with highest and lowest marks.
        Student highest = manager.findHighest();
        Student lowest = manager.findLowest();
        System.out.println("=========================================");
        System.out.println("         STUDENT SUMMARY REPORT");
        System.out.println("=========================================");
        // Display the complete student table
        printTable(manager.getAllStudents());
        System.out.println();
        // Display academic performance statistics.
        System.out.printf("Total students  : %d%n",manager.getCount());
        System.out.printf("Average Marks  : %.2f%n",manager.calculateAverage());
        System.out.printf("Highest Marks  : %.2f (%s)%n",highest.getMarks(),highest.getName());
        System.out.printf("Lowest Marks   : %.2f (%s)%n",lowest.getMarks(),lowest.getName());
        System.out.println("=========================================");
    }
}
