import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int target = 50;
        int guess = 0;

        while (guess != target) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (target > guess) {
                System.out.println("Too Low");
            } else if (target < guess) {
                System.out.println("Too High");
            } else {
                System.out.println("Correct!");
            }
        }

        sc.close();
    }
}