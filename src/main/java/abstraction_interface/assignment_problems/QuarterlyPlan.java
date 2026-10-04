package abstraction_interface.assignment_problems;

public class QuarterlyPlan implements MembershipPlan {

    @Override
    public double calculateFee() {
        return 1000 * 3 * 0.90;
    }

    @Override
    public String getPlanName() {
        return "Quarterly";
    }
}