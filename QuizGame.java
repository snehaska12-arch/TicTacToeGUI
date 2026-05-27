import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "1. Who developed Java?",
                "2. Which method is the entry point in Java?",
                "3. Which keyword is used for inheritance?",
                "4. Which symbol is used at the end of statement?",
                "5. Which package is imported automatically?",
                "6. Java is?"
        };

        String[][] options = {
                {"A. Microsoft", "B. Google", "C. Apple", "D. Sun Microsystems"},
                {"A. start()", "B. run()", "C. main()", "D. init()"},
                {"A. implement", "B. extends", "C. inherit", "D. super"},
                {"A. :", "B. ,", "C. ;", "D. ."},
                {"A. java.util", "B. java.io", "C. java.lang", "D. java.net"},
                {"A. Compiled", "B. Interpreted", "C. Platform Independent", "D. Machine"}
        };

        char[] answers = {'D', 'C', 'B', 'C', 'C', 'C'};

        int score = 0;

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer: ");
            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is: " + answers[i]);
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Score: " + score + "/" + questions.length);

        if (score == questions.length) {
            System.out.println("Excellent!");
        } else if (score >= 3) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        sc.close();
    }
}