package abstraction_interface.assignment_problems;

public class ScoutDrone extends Drone {
    private String droneId;

    public ScoutDrone(String droneId) {
        this.droneId = droneId;
    }

    @Override
    public String fly() {
        return droneId + " flying";
    }
}