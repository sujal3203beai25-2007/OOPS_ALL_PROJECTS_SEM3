//DAY9 => PROJECT 2

package DAY9_PROJECT;


import java.util.Scanner;

public class QuizResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        char[] answerKey = {'A', 'B', 'C', 'D', 'A', 'B', 'C', 'D', 'A', 'B'};

      
        char[] response = new char[10];

        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;
        int score = 0;

       
        System.out.println("Enter student responses (A, B, C, D or X for unattempted):");

        for (int i = 0; i < response.length; i++) {
            while (true) {
                System.out.print("Question " + (i + 1) + ": ");
                response[i] = Character.toUpperCase(sc.next().charAt(0));

                if (response[i] == 'A' || response[i] == 'B' ||
                    response[i] == 'C' || response[i] == 'D' ||
                    response[i] == 'X') {
                    break;
                } else {
                    System.out.println("Invalid input! Enter only A, B, C, D or X.");
                }
            }
        }

    
        for (int i = 0; i < answerKey.length; i++) {
            if (response[i] == 'X') {
                unattempted++;
            } else if (response[i] == answerKey[i]) {
                correct++;
                score++;
            } else {
                incorrect++;
            }
        }


        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);
        System.out.println("Score: " + score);

       
    }
}