package abstraction_interface.assignment_problems;

public class WashCycle {
    private Student student;
    private WashingMachine machine;
    private WashType washType;

    public WashCycle(
            Student student,
            WashingMachine machine,
            WashType washType) {

        this.student = student;
        this.machine = machine;
        this.washType = washType;
    }

    public double getCharge() {
        return washType.getCharge();
    }

    public int getDuration() {
        return washType.getDuration();
    }

    public Student getStudent() {
        return student;
    }

    public WashingMachine getMachine() {
        return machine;
    }

    public WashType getWashType() {
        return washType;
    }
}