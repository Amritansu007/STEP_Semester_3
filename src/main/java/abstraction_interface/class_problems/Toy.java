package abstraction_interface.class_problems;

public abstract class Toy {
    private static int nextToyNumber = 1000;
    private final String toyId;

    protected Toy() {
        toyId = "TOY-" + (++nextToyNumber);
    }

    public abstract String makeSound();

    public String getToyId() {
        return toyId;
    }
}