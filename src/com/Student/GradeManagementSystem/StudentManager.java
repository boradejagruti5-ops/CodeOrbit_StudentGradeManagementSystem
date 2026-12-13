package com.Student.GradeManagementSystem;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }
    public Student findByName(String name){
        for (Student s : students){
            if (s.getName().equalsIgnoreCase(name)){
                return s;
            }
        }
        return null;
    }
    public boolean removeStudent(String name){
        Student s = findByName(name);
        if (s==null){
            return false;
        }
        students.remove(s);
        return true;
    }
    public ArrayList<Student> getAllStudents(){
        return  new ArrayList<>(students);
    }
    public int getCount(){
        return students.size();
    }
    public boolean isEmpty(){
        return students.isEmpty();
    }
    public double calculateAverage(){
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for(Student s : students){
            total += s.getMarks();
        }
        return total/students.size();
    }
    public Student findHighest(){
        Student best = students.get(0);
        for(Student s: students){
            if(s.getMarks()> best.getMarks()){
                best = s;
            }
        }
        return best;
    }
    public Student findLowest(){
        Student worst = students.get(0);
        for(Student s : students){
            if(s.getMarks() < worst.getMarks()){
                worst = s;
            }
        }
        return worst;
    }

}
