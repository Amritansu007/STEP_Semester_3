package abstraction_interface.assignment_problems;

import java.util.ArrayList;
import java.util.List;

public class NoticeBoard {

    private List<Student> students;

    public NoticeBoard() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void postNotice(Notice notice) {

        if (!notice.isValid()) {
            System.out.println(
                    "Cannot post notice: "
                            + "At least one target department is required."
            );
            return;
        }

        System.out.println(
                "Notice '" + notice.getTitle()
                        + "' posted to "
                        + String.join(
                                ", ",
                                notice.getTargetDepartments()
                        )
                        + "."
        );

        for (Student student : students) {

            if (notice.getTargetDepartments()
                    .contains(student.getDepartment())) {

                for (NotificationChannel channel :
                        student.getChannels()) {

                    channel.send(student, notice);
                }
            }
        }
    }
}