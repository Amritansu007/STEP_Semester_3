package abstraction_interface.assignment_problems;

public class QuickWash implements WashType {

    @Override
    public int getDuration() {
        return 30;
    }

    @Override
    public double getCharge() {
        return 20;
    }

    @Override
    public String getName() {
        return "Quick";
    }
}