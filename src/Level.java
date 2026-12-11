public abstract class Level {

    public abstract void play();

    public void showLevelInfo(String levelName) {
        System.out.println();
        System.out.println("Now Entering: " + levelName);
        System.out.println("Prepare to make an important decision!");
    }

    public int getChoice(int min, int max) {
        return InputHelper.getChoice(min, max);
    }
}
