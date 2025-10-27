// src/Main.java
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Random RAND = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Craps!");

        boolean play = true;
        while (play) {
            // initial roll
            int d1 = rollDie();
            int d2 = rollDie();
            int sum = d1 + d2;
            System.out.printf("Rolled: %d and %d (sum = %d)%n", d1, d2, sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You crapped out and lost.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win.");
            } else {
                int point = sum;
                System.out.printf("Point is %d.%n", point);
                boolean roundOver = false;
                while (!roundOver) {
                    d1 = rollDie();
                    d2 = rollDie();
                    sum = d1 + d2;
                    System.out.printf("Rolled: %d and %d (sum = %d)%n", d1, d2, sum);

                    if (sum == point) {
                        System.out.println("Made point and won.");
                        roundOver = true;
                    } else if (sum == 7) {
                        System.out.println("Got a seven and lost.");
                        roundOver = true;
                    } else {
                        System.out.println("Trying for point...");
                    }
                }
            }

            System.out.print("Play again? (y/n): ");
            String response = scanner.nextLine().trim();
            play = response.equalsIgnoreCase("y");
        }

        System.out.println("Thanks for playing.");
        scanner.close();
    }

    private static int rollDie() {
        return RAND.nextInt(6) + 1;
    }
}