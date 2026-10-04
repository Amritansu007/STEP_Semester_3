package abstraction_interface.assignment_problems;

import java.util.HashSet;
import java.util.Set;

public class CampusNoticeBroadcaster {

    public static void main(String[] args) {

        Student asha =
                new Student("Asha", "CSE");

        asha.addChannel(
                new EmailChannel()
        );

        asha.addChannel(
                new AppChannel()
        );

        Student ravi =
                new Student("Ravi", "ECE");

        ravi.addChannel(
                new SmsChannel()
        );

        NoticeBoard board =
                new NoticeBoard();

        board.addStudent(asha);
        board.addStudent(ravi);

        Set<String> cse =
                new HashSet<>();

        cse.add("CSE");

        board.postNotice(
                new Notice(
                        "Lab Closed Tomorrow",
                        cse
                )
        );

        Set<String> departments =
                new HashSet<>();

        departments.add("CSE");
        departments.add("ECE");

        board.postNotice(
                new Notice(
                        "Fee Deadline Extended",
                        departments
                )
        );

        Set<String> empty =
                new HashSet<>();

        board.postNotice(
                new Notice(
                        "Sports Day",
                        empty
                )
        );
    }
}