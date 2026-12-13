package com.Student.GradeManagementSystem;

import java.util.Scanner;

/**
 * Handles user input and performs input validation.
 * Ensures that users enter valid strings, integers and decimal values.
 */
public class InputHelper {
    // Scanner object to read input from the console.
    private Scanner scanner = new Scanner(System.in);

    /**
     * Reads a non-empty string from the user.
     * Trims unnecessary spaces and rejects empty input.
     */
    public String readNonEmptyString(String prompt){
        while(true){
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()){
                return input;
            }
            System.out.println("Input can not be empty.");
        }
    }
    /**
     * Reads an integer within the specified minimum and maximum range.
     * Handles invalid input using NumberFormatException.
     */
    public int readInt(String prompt,int min,int max){
        while(true){
            System.out.println(prompt);
            try{
                int value = Integer.parseInt(scanner.nextLine().trim());
                if(value >= min && value <= max){
                    return value;
                }
            }catch (NumberFormatException e){
                System.out.println("Invalid input. Please enter a valid integer.");
            }
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }
    /**
     * Reads a decimal number within the specified range.
     * Useful for accepting student marks between 0 and 100.
     */
    public double readDouble(String prompt,double min,double max){
        while(true){
            System.out.println(prompt);
            try{
                double value = Double.parseDouble(scanner.nextLine().trim());
                if(value >= min && value <= max){
                    return value;
                }
            }catch (NumberFormatException e){
                System.out.println("Invalid input. Please enter a valid integer.");
            }
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }
}
