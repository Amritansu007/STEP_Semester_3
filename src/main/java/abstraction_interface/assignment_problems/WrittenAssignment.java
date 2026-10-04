package abstraction_interface.assignment_problems;

public class WrittenAssignment extends Assignment {

    public WrittenAssignment(
            String title,
            int maxMarks,
            int dueDay) {

        super(title, maxMarks, dueDay);
    }

    @Override
    public double applyLatePenalty(
            double marks,
            int lateDays) {

        return marks * Math.max(0, 1 - 0.20 * lateDays);
    }
}