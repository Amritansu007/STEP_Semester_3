package abstraction_interface.assignment_problems;

public class Submission {

    public enum Status {
        SUBMITTED,
        GRADED
    }

    private Student student;
    private Assignment assignment;
    private int submissionDay;
    private Status status;
    private double finalMarks;

    public Submission(
            Student student,
            Assignment assignment,
            int submissionDay) {

        this.student = student;
        this.assignment = assignment;
        this.submissionDay = submissionDay;
        this.status = Status.SUBMITTED;
    }

    public void grade(double awardedMarks) {

        if (status != Status.SUBMITTED) {
            System.out.println(
                    "Cannot grade: submission is already graded."
            );
            return;
        }

        int lateDays =
                Math.max(
                        0,
                        submissionDay - assignment.getDueDay()
                );

        finalMarks =
                assignment.applyLatePenalty(
                        awardedMarks,
                        lateDays
                );

        status = Status.GRADED;

        System.out.printf(
                "%s graded: %.0f/%d",
                student.getName(),
                finalMarks,
                assignment.getMaxMarks()
        );

        if (lateDays > 0) {
            int penalty =
                    assignment instanceof CodingAssignment
                            ? lateDays * 10
                            : lateDays * 20;

            System.out.println(
                    " after " + penalty
                            + "% late penalty. Status: Graded."
            );
        } else {
            System.out.println(
                    ". Status: Graded."
            );
        }
    }

    public void resubmit(int newSubmissionDay) {

        if (status == Status.GRADED) {
            System.out.println(
                    "Cannot resubmit: '"
                            + assignment.getTitle()
                            + "' has already been graded."
            );
            return;
        }

        submissionDay = newSubmissionDay;
    }

    public Status getStatus() {
        return status;
    }

    public double getFinalMarks() {
        return finalMarks;
    }
}