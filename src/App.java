import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("         ADVENTURE TIME");
        System.out.println("================================");
        System.out.println("Main Character: Jungwon");
        System.out.println();
        System.out.println("Jungwon discovers a mysterious music shop.");
        System.out.println("After entering the shop, he travels back to 1995.");
        System.out.println("He meets his parents when they were young.");
        System.out.println("Both of his parents are mute.");
        System.out.println();

        System.out.println("[1] Start Game");
        System.out.println("[2] Exit");
        System.out.print("Choose: ");
        int choice = input.nextInt();

        if (choice == 1) {
            int[] decisions = GameLevels.play(input);
            GameEnding.show(input, decisions);
        } else {
            System.out.println("Thank you for playing!");
        }

        input.close();
    }
}
