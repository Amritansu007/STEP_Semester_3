package abstraction_interface.assignment_problems;

public class DeliveryDrone extends Drone implements Trackable {
    private String droneId;
    private String location;

    public DeliveryDrone(String droneId, String location) {
        this.droneId = droneId;
        this.location = location;
    }

    @Override
    public String fly() {
        return droneId + " flying";
    }

    @Override
    public String getLocation() {
        return droneId + " at " + location;
    }
}