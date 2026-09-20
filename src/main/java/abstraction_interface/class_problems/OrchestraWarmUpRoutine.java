package abstraction_interface.class_problems;

public class OrchestraWarmUpRoutine {
    public static void main(String[] args) {

        StringInstrument s = new StringInstrument();
        System.out.println(s.play());

        Violin v = new Violin();
        System.out.println(v.play());
    }
}