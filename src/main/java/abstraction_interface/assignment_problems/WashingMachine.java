package abstraction_interface.assignment_problems;

public class WashingMachine {
    private String machineId;
    private boolean busy;

    public WashingMachine(String machineId) {
        this.machineId = machineId;
        this.busy = false;
    }

    public String getMachineId() {
        return machineId;
    }

    public boolean isAvailable() {
        return !busy;
    }

    public void startMachine() {
        busy = true;
    }

    public void completeCycle() {
        busy = false;
    }
}