package grad;

import java.util.Scanner;

public class GradeC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Student Grade System ---");
        System.out.print("Enter numerical score: ");
        
      
        if (input.hasNextInt()) {
            int score = input.nextInt();
            String result;

            // Using a simple scale
            if (score > 100 || score < 0) {
                result = "Invalid (Score must be 0-100)";
            } else if (score >= 90) {
                result = "A";
            } else if (score >= 80) {
                result = "B";
            } else if (score >= 70) {
                result = "C";
            } else if (score >= 60) {
                result = "D";
            } else {
                result = "F";
            }

            System.out.println("Final Grade: " + result);
        } else {
            System.out.println("Error: Please enter a whole number.");
        }

        input.close();
    }
}