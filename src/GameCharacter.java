public abstract class GameCharacter {

    private final String name;

    public GameCharacter(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void introduce();
}
