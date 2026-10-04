package abstraction_interface.assignment_problems;

public class Membership {

    public enum Status {
        ACTIVE,
        FROZEN,
        EXPIRED
    }

    private Member member;
    private MembershipPlan plan;
    private Status status;

    public Membership(
            Member member,
            MembershipPlan plan) {

        this.member = member;
        this.plan = plan;
        this.status = Status.ACTIVE;
    }

    public double getFee() {
        return plan.calculateFee();
    }

    public Status getStatus() {
        return status;
    }

    public Member getMember() {
        return member;
    }

    public void checkIn() {
        if (status == Status.ACTIVE) {
            System.out.println(
                    member.getName()
                            + " checked in successfully."
            );
        } else {
            System.out.println(
                    "Check-in denied: "
                            + member.getName()
                            + "'s membership is "
                            + status + "."
            );
        }
    }

    public void freeze() {
        if (status == Status.EXPIRED) {
            System.out.println(
                    "Cannot freeze an Expired membership."
            );
            return;
        }

        if (status == Status.FROZEN) {
            System.out.println(
                    member.getName()
                            + "'s membership is already Frozen."
            );
            return;
        }

        status = Status.FROZEN;

        System.out.println(
                member.getName()
                        + "'s membership frozen."
        );

        System.out.println(
                "Status: Frozen."
        );
    }

    public void unfreeze() {
        if (status == Status.EXPIRED) {
            System.out.println(
                    "Cannot unfreeze an Expired membership."
            );
            return;
        }

        if (status != Status.FROZEN) {
            System.out.println(
                    "Cannot unfreeze an Active membership."
            );
            return;
        }

        status = Status.ACTIVE;

        System.out.println(
                member.getName()
                        + "'s membership unfrozen."
        );

        System.out.println(
                "Status: Active."
        );
    }

    public void expire() {
        if (status == Status.EXPIRED) {
            return;
        }

        status = Status.EXPIRED;

        System.out.println(
                member.getName()
                        + "'s membership expired."
        );

        System.out.println(
                "Status: Expired."
        );
    }
}