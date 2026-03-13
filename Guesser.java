import java.util.Scanner;

public class Guesser {

    Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Guesser g = new Guesser();
        g.run();
    }

    public void run() {

        int choice = -1;

        while (choice != 0) {

            System.out.println("0) Exit");
            System.out.println("1) Human Guesser");
            System.out.println("2) Computer guesser");
            System.out.print("\nPlease enter 0-2: ");

            choice = input.nextInt();

            if (choice == 1) {
                humanGuesser();
            }
            else if (choice == 2) {
                computerGuesser();
            }
        }
    }

    public void humanGuesser() {

        System.out.println("human guesser");

        int number = (int)(Math.random() * 100) + 1;
        System.out.println(number);

        int guess = 0;
        int tries = 1;

        while (guess != number) {

            System.out.print(tries + ") Please enter a number: ");
            guess = input.nextInt();

            if (guess < number) {
                System.out.println("too low...");
            }
            else if (guess > number) {
                System.out.println("too high...");
            }
            else {
                System.out.println("got it!");
                System.out.println("\nVery good!\n");
            }

            tries++;
        }
    }

    public void computerGuesser() {

        System.out.println("computer guesser");

        int low = 1;
        int high = 100;
        int tries = 1;

        while (true) {

            int guess = (low + high) / 2;

            System.out.println(tries + ") I guess " + guess);
            System.out.print("Too (H)igh, too (L)ow, or (C)orrect? ");

            String response = input.next();

            if (response.equalsIgnoreCase("c")) {
                break;
            }
            else if (response.equalsIgnoreCase("h")) {
                high = guess - 1;
            }
            else if (response.equalsIgnoreCase("l")) {
                low = guess + 1;
            }

            tries++;
        }

        System.out.println();
    }
}
