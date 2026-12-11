public class Level4 extends Level {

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
