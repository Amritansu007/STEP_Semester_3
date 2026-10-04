package abstraction_interface.practice_problems;

public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(String name) {
        super(name);
    }

    @Override
    public boolean isLeaveAllowed(int days) {
        return days > 0 && days <= 15;
    }
}