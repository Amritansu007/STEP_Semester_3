package abstraction_interface.assignment_problems;

public class Tablet extends ClassroomDevice implements Chargeable {
    private String tabletId;

    public Tablet(String tabletId) {
        this.tabletId = tabletId;
    }

    @Override
    public String operate() {
        return tabletId + " displaying lesson";
    }

    @Override
    public String charge() {
        return tabletId + " charging";
    }

    @Override
    public String charge(int minutes) {
        return tabletId + " charging for " + minutes + " minutes";
    }
}