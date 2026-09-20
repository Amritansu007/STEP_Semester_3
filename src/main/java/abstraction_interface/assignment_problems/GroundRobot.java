package abstraction_interface.assignment_problems;

public class GroundRobot implements Trackable {
    private String robotId;
    private String location;

    public GroundRobot(String robotId, String location) {
        this.robotId = robotId;
        this.location = location;
    }

    @Override
    public String getLocation() {
        return robotId + " at " + location;
    }
}