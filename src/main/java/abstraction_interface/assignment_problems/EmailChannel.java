package abstraction_interface.assignment_problems;

public class EmailChannel implements NotificationChannel {

    @Override
    public void send(Student student, Notice notice) {
        System.out.println(
                "[Email → " + student.getName() + "] "
                        + notice.getTitle()
        );
    }

    @Override
    public String getChannelName() {
        return "Email";
    }
}
