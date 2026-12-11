public class Level2 extends Level {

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
