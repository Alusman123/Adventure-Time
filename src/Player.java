public class Player extends GameCharacter {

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
