public class Game {

    private final Player player = new Player("Player");
    private final Parent parents = new Parent("Parents");
    private final Level[] levels = {
        new Level1(),
        new Level2(),
        new Level3(),
        new Level4()
    };

    public void start() {
        showTitle();
        showStory();
        introduceCharacters();
        playLevels();
        showEnding();
        InputHelper.close();
    }

    private void showTitle() {
        System.out.println("ADVENTURE TIME");
        System.out.println("The adventure begins now!");
        System.out.println("Your decisions will shape the future.");
        System.out.println("Choose your answers carefully to continue the story.");
        System.out.println("Every choice has a consequence!");
        System.out.println();
    }

    private void showStory() {
        System.out.println("Player lives with their parents.");
        System.out.println("Both of their parents are mute.");
        System.out.println("One day, Player travels back to the past.");
        System.out.println("Player must solve their problems to return to the present.");
        System.out.println("Every choice can change the future.");
    }

    private void introduceCharacters() {
        player.introduce();
        player.showStatus();
        parents.introduce();
        System.out.println("Your adventure starts now!");
    }

    private void playLevels() {
        for (Level level : levels) {
            level.play();
        }
    }

    private void showEnding() {
        System.out.println();
        System.out.println("Thank you for playing ADVENTURE TIME!");

        if (InputHelper.askReplay()) {
            System.out.println("Thank you for your interest!");
            System.out.println("Please restart the program to play again.");
        } else {
            System.out.println("Goodbye!");
        }
    }
}
