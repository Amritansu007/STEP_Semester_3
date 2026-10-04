package abstraction_interface.assignment_problems;

public class AssignmentSubmissionPortal {

    public static Submission submit(
            Student student,
            Assignment assignment,
            int submissionDay) {

        int lateDays =
                Math.max(
                        0,
                        submissionDay - assignment.getDueDay()
                );

        Submission submission =
                new Submission(
                        student,
                        assignment,
                        submissionDay
                );

        System.out.println(
                student.getName()
                        + "'s submission for '"
                        + assignment.getTitle()
                        + "' received ("
                        + (lateDays == 0
                            ? "on time"
                            : lateDays + " days late")
                        + "). Status: Submitted."
        );

        return submission;
    }

    public static void main(String[] args) {

        Student asha = new Student("Asha");
        Student ravi = new Student("Ravi");

        Assignment coding =
                new CodingAssignment(
                        "Linked List Lab",
                        50,
                        10
                );

        Assignment written =
                new WrittenAssignment(
                        "Design Essay",
                        50,
                        12
                );

        Submission ashaSubmission =
                submit(asha, coding, 10);

        Submission raviSubmission =
                submit(ravi, written, 14);

        ashaSubmission.grade(45);
        raviSubmission.grade(40);

        ashaSubmission.resubmit(11);
    }
}