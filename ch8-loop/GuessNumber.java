import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        try {
        int Guess = rand.nextInt(100);
        int number;
        boolean isCorrect = false;
        int score = 100;

        while (!isCorrect) {
            IO.print("Please Enter Guess Number :");
            number = scanner.nextInt();
            if (number>Guess) {
                IO.println("Too much");
            }
            if (number<Guess) {
                IO.println("Less Number");
            }
            if (number == Guess) {
                isCorrect = true;
            }
            score--;
        }
        IO.println("coungraturation");
        IO.println("Your score is "+score);
    } catch (Exception e) {
        IO.println("Incorrect Input");
    }
    }
}

