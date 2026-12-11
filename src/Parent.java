public class Parent extends GameCharacter {

    public Parent(String name) {
        super(name);
    }

    @Override
    public void introduce() {
        System.out.println(getName() + " are both mute.");
    }
}
