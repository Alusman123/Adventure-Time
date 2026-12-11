public class Level1 extends Level {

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
