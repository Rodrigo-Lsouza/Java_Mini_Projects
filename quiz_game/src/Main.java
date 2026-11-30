import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {"What is the main function of router?",
                              "Which part of the computer is considered the brain?",
                              "What year was Facebook launched",
                              "Who is known as the father of computer",
                              "What was the first programming language"};

        String[][] options = {{"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
                              {"1. CPU", "2. Hard Drives", "3. RAM", "4. GPU"},
                              {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                              {"1. Steve Jobs", "2. Bill Gates", "3. Allan Turing", "4. Charles Baggage"},
                              {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};

        int[] answer = {3, 1, 2, 4, 3};
        int score = 0;
        int guess;

        System.out.println("*****************************");
        System.out.println("Welcom to the Java Quiz Game!");
        System.out.println("*****************************");

        for(int i = 0; i < questions.length;i++){
            System.out.println(questions[i]);
            for(String option: options[i]){
                System.out.println(option);
            }
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            if(guess == answer[i]){
                System.out.println("Corret!");
                score++;
            }
            else {
                System.out.println("Wrong!");
            }
        };
        System.out.println("Your final score is: " + score + "out of " + questions.length);

        //  Get guess from user
        //  check our guess
        //display final score

        sc.close();
    }
}