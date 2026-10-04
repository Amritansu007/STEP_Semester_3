package abstraction_interface.practice_problems;

abstract class Instrument {
    public abstract String play();
}

class StringInstrument extends Instrument {

    public StringInstrument() {
    }

    @Override
    public String play() {
        return "Strumming the strings";
    }
}

class Violin extends StringInstrument {

    public Violin() {
    }

    @Override
    public String play() {
        return super.play() + ", with a bow drawn across four strings";
    }
}

public class OrchestraWarmUpRoutine {

    public static void main(String[] args) {
        StringInstrument stringInstrument = new StringInstrument();
        Violin violin = new Violin();

        System.out.println(stringInstrument.play());
        System.out.println(violin.play());
    }
}