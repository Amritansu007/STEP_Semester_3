package abstraction_interface.assignment_problems;

public class AnnualPlan implements MembershipPlan {

    @Override
    public double calculateFee() {
        return 1000 * 12 * 0.75;
    }

    @Override
    public String getPlanName() {
        return "Annual";
    }
}
