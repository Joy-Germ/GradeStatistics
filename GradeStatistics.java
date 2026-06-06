// This program gathers 10 grades and calculates
// the average, maximum, and minimum grade.

import java.util.Scanner;

public class GradeStatistics {
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        float[] grades = new float[10];
        float averageGrade = 0;
        float maxGrade = 0;
        float minGrade = 200.0f;

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter grade " + (i + 1) +": ");
            grades[i] = scnr.nextFloat();
        }
        
// This code could be improved if I added a function that checks the user input. 
// If the number is negative, above 100, or includes letters,
// the program would ask the user to enter a valid grade.

        for (int i = 0; i < 10; i++) {

            averageGrade = averageGrade + grades[i];

            if (grades[i] > maxGrade) {
                maxGrade = grades[i];
            }

            if (grades[i] < minGrade) {
                minGrade = grades[i];
            }
        }

// averageGrade is calculated after the loop because we don't want all 10 numbers 
// individually divided by 10.

        averageGrade = averageGrade / 10;

// After debugging I learned that if I don't close the previous for loop,
// the second for loop will not allow me to declare (int i) again.

        for (int i = 0; i < 10; i++) {
            System.out.println("Grade " + (i + 1) + ": " + grades[i]);
        }
        System.out.println("Average grade: " + averageGrade);
        System.out.println("Maximum grade: " + maxGrade);
        System.out.println("Minimum grade: " + minGrade);

// I learned that it is best practice to 
// close the scnr to prevent memory leaks.

        scnr.close();
        }
    }

