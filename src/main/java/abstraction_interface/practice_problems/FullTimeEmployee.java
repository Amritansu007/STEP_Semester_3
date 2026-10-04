package abstraction_interface.practice_problems;

public class FullTimeEmployee extends Employee {

    public FullTimeEmployee(String name) {
        super(name);
    }

    @Override
    public boolean isLeaveAllowed(int days) {
        return days > 0 && days <= 30;
    }
}