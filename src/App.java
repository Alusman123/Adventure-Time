import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean helpedParents = false;
        boolean fatherHearing = false;
        boolean originalMother = false;

        System.out.println("==================================");
        System.out.println("          ADVENTURE TIME");
        System.out.println("==================================");
        System.out.println();
        System.out.println("You are Jungwon.");
        System.out.println("Your parents are both mute.");
        System.out.println("One day, you discover a mysterious music shop.");
        System.out.println("You are given a chance to travel back in time.");
        System.out.println();

        System.out.println("[1] Start Game");
        System.out.println("[2] Exit Game");
        System.out.print("Enter your choice: ");
        int start = input.nextInt();

        if (start == 2) {
            System.out.println("Thank you for playing Adventure Time!");
            input.close();
            return;
        }

        if (start != 1) {
            System.out.println("Invalid choice!");
            input.close();
            return;
        }

        // INTRODUCTION
        System.out.println();
        System.out.println("You entered the mysterious music shop.");
        System.out.println("A strange event gives you the power to travel to 1995.");
        System.out.println();
        System.out.println("[1] Travel to 1995");
        System.out.println("[2] Stay in the Present");
        System.out.print("Choose: ");
        int travel = input.nextInt();

        if (travel == 2) {
            System.out.println("You decided to stay in the present.");
            System.out.println("END OF GAME");
            input.close();
            return;
        }

        if (travel != 1) {
            System.out.println("Invalid choice!");
            input.close();
            return;
        }

        System.out.println();
        System.out.println("You successfully traveled to 1995!");
        System.out.println("Your journey begins.");

        // LEVEL 1
        System.out.println();
        System.out.println("==================================");
        System.out.println("LEVEL 1: FINANCIAL STRUGGLE");
        System.out.println("==================================");
        System.out.println("You discover that your parents are");
        System.out.println("experiencing financial problems.");
        System.out.println("They need your help to overcome their struggles.");
        System.out.println();
        System.out.println("[1] Help the parents");
        System.out.println("[2] Do not help the parents");
        System.out.print("Choose: ");
        int help = input.nextInt();

        if (help == 1) {
            helpedParents = true;
            System.out.println("You helped your parents!");
            System.out.println("Mission completed.");
        } else if (help == 2) {
            System.out.println("You decided not to help.");
            System.out.println("You will face another challenge.");
            System.out.println("Mission completed.");
        } else {
            System.out.println("Invalid choice!");
            System.out.println("You failed to help your parents.");
        }

        // LEVEL 2
        System.out.println();
        System.out.println("==================================");
        System.out.println("LEVEL 2: FATHER'S ACCIDENT");
        System.out.println("==================================");
        System.out.println("Your father is about to experience an accident.");
        System.out.println("You have a chance to change his future.");
        System.out.println();
        System.out.println("[1] Prevent the accident");
        System.out.println("[2] Do not prevent the accident");
        System.out.print("Choose: ");
        int accident = input.nextInt();

        if (accident == 1) {
            fatherHearing = true;
            System.out.println("You prevented the accident!");
            System.out.println("Your father remains hearing.");
        } else if (accident == 2) {
            fatherHearing = false;
            System.out.println("You failed to prevent the accident.");
            System.out.println("Your father becomes deaf.");
        } else {
            System.out.println("Invalid choice!");
            System.out.println("Your father becomes deaf.");
        }

        // LEVEL 3
        System.out.println();
        System.out.println("==================================");
        System.out.println("LEVEL 3: MOTHER'S STORY");
        System.out.println("==================================");
        System.out.println("You discover an important event");
        System.out.println("in your mother's past.");
        System.out.println();
        System.out.println("[1] Save the original mother");
        System.out.println("[2] Do not save the original mother");
        System.out.print("Choose: ");
        int mother = input.nextInt();

        if (mother == 1) {
            originalMother = true;
            System.out.println("You saved your original mother!");
            System.out.println("Your parents stay together.");
        } else if (mother == 2) {
            originalMother = false;
            System.out.println("You changed the past.");
            System.out.println("A different mother becomes part of your future.");
        } else {
            System.out.println("Invalid choice!");
            System.out.println("Your original mother was not saved.");
        }

        // LEVEL 4
        System.out.println();
        System.out.println("==================================");
        System.out.println("LEVEL 4: FINAL CHALLENGE");
        System.out.println("==================================");
        System.out.println("You have reached the final challenge.");
        System.out.println("Choose the future you want to create.");
        System.out.println();
        System.out.println("[1] Wealthy and Successful Family");
        System.out.println("[2] Accident Prevented");
        System.out.println("[3] Different Mother");
        System.out.println("[4] Parents Never Meet");
        System.out.print("Choose your future: ");
        int future = input.nextInt();

        // FOUR POSSIBLE OUTCOMES
        System.out.println();
        System.out.println("==================================");
        System.out.println("          FINAL OUTCOME");
        System.out.println("==================================");

        switch (future) {
            case 1:
                System.out.println("FUTURE 1: WEALTHY AND SUCCESSFUL FAMILY");
                System.out.println("Your family lives a wealthy and successful life.");
                break;

            case 2:
                System.out.println("FUTURE 2: ACCIDENT PREVENTED");
                System.out.println("Your father's accident was prevented.");
                break;

            case 3:
                System.out.println("FUTURE 3: DIFFERENT MOTHER");
                System.out.println("Your future now has a different mother.");
                break;

            case 4:
                System.out.println("FUTURE 4: PARENTS NEVER MEET");
                System.out.println("Your parents never meet in this timeline.");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        // JOURNEY SUMMARY
        System.out.println();
        System.out.println("==================================");
        System.out.println("         JOURNEY SUMMARY");
        System.out.println("==================================");
        System.out.println("Helped Parents: " + (helpedParents ? "YES" : "NO"));
        System.out.println("Father Remains Hearing: " + (fatherHearing ? "YES" : "NO"));
        System.out.println("Saved Original Mother: " + (originalMother ? "YES" : "NO"));

        System.out.println();
        System.out.println("Thank you for playing!");
        System.out.println("       ADVENTURE TIME");
        System.out.println("==================================");

        input.close();
    }
}
