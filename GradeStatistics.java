// This program gathers 10 grades and calculates
// the average, maximum, and minimum grade.

import java.util.Scanner;

public class GradeStatistics {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        float[] grades = new float[10];

        // INPUT PHASE (validated)
        for (int i = 0; i < 10; i++) {
            grades[i] = getValidGrade(scnr, i);
        }

        // INITIALIZE using real data (not fake sentinel values)
        float maxGrade = grades[0];
        float minGrade = grades[0];
        float averageGrade = 0;

        // PROCESSING PHASE
        for (int i = 0; i < 10; i++) {

            averageGrade += grades[i];

            if (grades[i] > maxGrade) {
                maxGrade = grades[i];
            }

            if (grades[i] < minGrade) {
                minGrade = grades[i];
            }
        }

        averageGrade = averageGrade / 10;

        // OUTPUT PHASE
        for (int i = 0; i < 10; i++) {
            System.out.println("Grade " + (i + 1) + ": " + grades[i]);
        }

        System.out.println("Average grade: " + averageGrade);
        System.out.println("Maximum grade: " + maxGrade);
        System.out.println("Minimum grade: " + minGrade);

        scnr.close();
    }

    // VALIDATION METHOD (modular + reusable)
    public static float getValidGrade(Scanner scnr, int index) {

        float grade;

        while (true) {

            System.out.print("Enter grade " + (index + 1) + ": ");

            if (scnr.hasNextFloat()) {
                grade = scnr.nextFloat();

                if (grade >= 0 && grade <= 100) {
                    return grade;
                } else {
                    System.out.println("Invalid grade. Must be 0–100.");
                }

            } else {
                System.out.println("Invalid input. Please enter a number.");
                scnr.next(); // clear invalid input
            }
        }
    }
}