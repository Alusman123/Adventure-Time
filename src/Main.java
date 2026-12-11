import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        Player player = new Player("Player");
        Parent parents = new Parent("Parents");

        System.out.println("ADVENTURE TIME");
        System.out.println("The adventure begins now!");
        System.out.println("Your decisions will shape the future.");
        System.out.println("Choose your answers carefully to continue the story.");
        System.out.println("Every choice has a consequence!");
        System.out.println();

        System.out.println("Player lives with their parents.");
        System.out.println("Both of their parents are mute.");
        System.out.println("One day, Player travels back to the past.");
        System.out.println("Player must solve their problems to return to the present.");
        System.out.println("Every choice can change the future.");


        player.introduce();
        player.showStatus();
        parents.introduce();
        System.out.println("Your adventure starts now!");

        Level[] levels = {
            new Level1(),
            new Level2(),
            new Level3(),
            new Level4()
        };

        for (Level level : levels) {
            level.play();
        }

        System.out.println();
        System.out.println("Thank you for playing ADVENTURE TIME!");

        if (askReplay()) {
            System.out.println("Thank you for your interest!");
            System.out.println("Please restart the program to play again.");
        } else {
            System.out.println("Goodbye!");
        }

        input.close();
    }

    static boolean askReplay() {
        System.out.println();
        System.out.println("Would you like to play again?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        int choice;

        while (true) {
            System.out.print("Enter your choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();

                if (choice == 1 || choice == 2) {
                    return choice == 1;
                }
            } else {
                input.nextLine();
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    static abstract class GameCharacter {

        private String name;

        public GameCharacter(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract void introduce();
    }

    static class Player extends GameCharacter {

        public Player(String name) {
            super(name);
        }

        @Override
        public void introduce() {
            System.out.println("Main Character: " + getName());
        }

        public void showStatus() {
            System.out.println();
            System.out.println("PLAYER STATUS");
            System.out.println("Name: " + getName());
            System.out.println("Status: Traveling Through Time");
        }
    }

    static class Parent extends GameCharacter {

        public Parent(String name) {
            super(name);
        }

        @Override
        public void introduce() {
            System.out.println(getName() + " are both mute.");
        }
    }

    static abstract class Level {

        public abstract void play();

        public void showLevelInfo(String levelName) {
            System.out.println();
            System.out.println("Now Entering: " + levelName);
            System.out.println("Prepare to make an important decision!");
        }

        public int getChoice(int min, int max) {

            int choice;

            while (true) {
                System.out.print("Enter your choice: ");

                if (input.hasNextInt()) {
                    choice = input.nextInt();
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
    }

    static class Level1 extends Level {

        @Override
        public void play() {

            showLevelInfo("Level 1: The First Meeting");

            System.out.println("Player arrives in the past.");
            System.out.println("They see their parents when they are still young.");
            System.out.println("They accidentally drop their belongings.");
            System.out.println("What should Player do?");
            System.out.println("1. Help them.");
            System.out.println("2. Leave them alone.");

            int choice = getChoice(1, 2);

            if (choice == 1) {
                System.out.println("Player helps their parents.");
                System.out.println("They become friends.");
            } else {
                System.out.println("Player leaves them alone.");
                System.out.println("They eventually find their belongings.");
            }
        }
    }

    static class Level2 extends Level {

        @Override
        public void play() {

            showLevelInfo("Level 2: Father's Story");

            System.out.println("Player discovers their father's past.");
            System.out.println("Their father is about to experience an accident.");
            System.out.println("What should Player do?");
            System.out.println("1. Warn their father.");
            System.out.println("2. Do nothing.");

            int choice = getChoice(1, 2);

            if (choice == 1) {
                System.out.println("Player warns their father.");
                System.out.println("Their father avoids the accident.");
            } else {
                System.out.println("Player does nothing.");
                System.out.println("Their father becomes deaf.");
            }
        }
    }

    static class Level3 extends Level {

        @Override
        public void play() {

            showLevelInfo("Level 3: Mother's Story");

            System.out.println("Player discovers their mother's past.");
            System.out.println("Their mother is facing a difficult situation.");
            System.out.println("What should Player do?");
            System.out.println("1. Help their mother.");
            System.out.println("2. Let her make her own decision.");

            int choice = getChoice(1, 2);

            if (choice == 1) {
                System.out.println("Player helps their mother.");
                System.out.println("Their parents stay together.");
            } else {
                System.out.println("Player lets their mother decide.");
                System.out.println("Their father meets a different woman.");
            }
        }
    }

    static class Level4 extends Level {

        @Override
        public void play() {

            showLevelInfo("Level 4: Final Challenge");

            System.out.println("Player must choose their final future.");
            System.out.println("1. Wealthy and Successful Family");
            System.out.println("2. Accident Prevented");
            System.out.println("3. Different Mother");
            System.out.println("4. Parents Never Meet");

            int choice = getChoice(1, 4);

            switch (choice) {
                case 1:
                    System.out.println("Future 1: Wealthy and Successful Family");
                    System.out.println("Player returns to a happy and successful family.");
                    break;

                case 2:
                    System.out.println("Future 2: Accident Prevented");
                    System.out.println("Their father avoids the accident.");
                    break;

                case 3:
                    System.out.println("Future 3: Different Mother");
                    System.out.println("Player returns to a future with a different mother.");
                    break;

                case 4:
                    System.out.println("Future 4: Parents Never Meet");
                    System.out.println("Their parents never meet in this timeline.");
                    break;
            }
        }
    }
}