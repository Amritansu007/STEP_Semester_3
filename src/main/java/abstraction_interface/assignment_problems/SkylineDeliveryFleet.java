package abstraction_interface.assignment_problems;

public class SkylineDeliveryFleet {

    public static String getLocationIfTrackable(Object o) {
        if (o instanceof Trackable) {
            Trackable trackable = (Trackable) o;
            return trackable.getLocation();
        }

        return "Tracking not available";
    }

    public static void main(String[] args) {
        DeliveryDrone deliveryDrone =
                new DeliveryDrone("DR-1", "Sector 4");

        ScoutDrone scoutDrone =
                new ScoutDrone("SC-1");

        GroundRobot groundRobot =
                new GroundRobot("GR-1", "Sector 4");

        System.out.println(getLocationIfTrackable(deliveryDrone));
        System.out.println(getLocationIfTrackable(scoutDrone));
        System.out.println(getLocationIfTrackable(groundRobot));
    }
}