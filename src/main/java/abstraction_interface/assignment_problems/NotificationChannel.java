package abstraction_interface.assignment_problems;

public interface NotificationChannel {
    void send(Student student, Notice notice);
    String getChannelName();
}