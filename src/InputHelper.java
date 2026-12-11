import java.util.Scanner;

public class InputHelper {

    private static final Scanner input = new Scanner(System.in);

    public static int getChoice(int min, int max) {
        while (true) {
            System.out.print("Enter your choice: ");

            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine();

                if (choice >= min && choice <= max) {
                    return choice;
                }
            } else {
                input.nextLine();
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    public static boolean askReplay() {
        System.out.println();
        System.out.println("Would you like to play again?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        return getChoice(1, 2) == 1;
    }

    public static void close() {
        input.close();
    }
}
