package unit1;

import java.util.Scanner;

/**
 * CS1102 - Programming Assignment Unit 1
 * Simple Quiz Game (5 multiple-choice questions)
 * - Validates user input (A, B, C, D)
 * - Uses if statements + switch-case
 * - Calculates final score as a percentage
 */
public class QuizGame {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int score = 0;
        final int totalQuestions = 5;

        System.out.println("Welcome to the Quiz Game!");
        System.out.println("Type A, B, C, or D to answer each question.\n");

        if (askQuestion1(input)) score++;
        if (askQuestion2(input)) score++;
        if (askQuestion3(input)) score++;
        if (askQuestion4(input)) score++;
        if (askQuestion5(input)) score++;

        // Compute percentage score
        double percentage = ((double) score / totalQuestions) * 100.0;

        // Display final score
        System.out.println("\n===== QUIZ RESULTS =====");
        System.out.println("Correct answers: " + score + " out of " + totalQuestions);
        System.out.printf("Final score: %.2f%%\n", percentage);

        input.close();
    }

    /**
     * Reads and validates input to ensure user enters A/B/C/D only.
     * Converts lowercase to uppercase.
     */
    private static char readValidAnswer(Scanner input) {
        while (true) {
            System.out.print("Your answer (A/B/C/D): ");
            String userInput = input.nextLine().trim();

            // Validate: must be exactly 1 character
            if (userInput.length() != 1) {
                System.out.println("Invalid input. Please enter only one letter: A, B, C, or D.\n");
                continue;
            }

            char answer = Character.toUpperCase(userInput.charAt(0));

            // Validate range using if statement
            if (answer == 'A' || answer == 'B' || answer == 'C' || answer == 'D') {
                return answer;
            } else {
                System.out.println("Invalid choice. Please enter A, B, C, or D.\n");
            }
        }
    }

    // Question 1
    private static boolean askQuestion1(Scanner input) {
        System.out.println("Q1) Which keyword is used to create an object in Java?");
        System.out.println("A) class");
        System.out.println("B) new");
        System.out.println("C) void");
        System.out.println("D) import");

        char answer = readValidAnswer(input);

        // switch-case to check correctness
        switch (answer) {
            case 'B':
                System.out.println("Correct!\n");
                return true;
            default:
                System.out.println("Incorrect. The correct answer is B.\n");
                return false;
        }
    }

    // Question 2
    private static boolean askQuestion2(Scanner input) {
        System.out.println("Q2) Which data type is used to store whole numbers in Java?");
        System.out.println("A) int");
        System.out.println("B) double");
        System.out.println("C) boolean");
        System.out.println("D) char");

        char answer = readValidAnswer(input);

        switch (answer) {
            case 'A':
                System.out.println("Correct!\n");
                return true;
            default:
                System.out.println("Incorrect. The correct answer is A.\n");
                return false;
        }
    }

    // Question 3
    private static boolean askQuestion3(Scanner input) {
        System.out.println("Q3) What symbol is used to end a statement in Java?");
        System.out.println("A) :");
        System.out.println("B) .");
        System.out.println("C) ;");
        System.out.println("D) ,");

        char answer = readValidAnswer(input);

        switch (answer) {
            case 'C':
                System.out.println("Correct!\n");
                return true;
            default:
                System.out.println("Incorrect. The correct answer is C.\n");
                return false;
        }
    }

    // Question 4
    private static boolean askQuestion4(Scanner input) {
        System.out.println("Q4) Which of these is a loop in Java?");
        System.out.println("A) if");
        System.out.println("B) switch");
        System.out.println("C) for");
        System.out.println("D) break");

        char answer = readValidAnswer(input);

        switch (answer) {
            case 'C':
                System.out.println("Correct!\n");
                return true;
            default:
                System.out.println("Incorrect. The correct answer is C.\n");
                return false;
        }
    }

    // Question 5
    private static boolean askQuestion5(Scanner input) {
        System.out.println("Q5) Which method is the entry point of a Java program?");
        System.out.println("A) start()");
        System.out.println("B) run()");
        System.out.println("C) main()");
        System.out.println("D) program()");

        char answer = readValidAnswer(input);

        switch (answer) {
            case 'C':
                System.out.println("Correct!\n");
                return true;
            default:
                System.out.println("Incorrect. The correct answer is C.\n");
                return false;
        }
    }
}
