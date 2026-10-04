package abstraction_interface.assignment_problems;

public class SmsChannel implements NotificationChannel {

    @Override
    public void send(Student student, Notice notice) {
        System.out.println(
                "[SMS → " + student.getName() + "] "
                        + notice.getTitle()
        );
    }

    @Override
    public String getChannelName() {
        return "SMS";
    }
}