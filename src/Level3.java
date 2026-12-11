public class Level3 extends Level {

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
