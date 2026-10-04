package abstraction_interface.assignment_problems;

public class FitZoneMembershipDesk {

    public static Membership buyMembership(
            Member member,
            MembershipPlan plan) {

        Membership membership =
                new Membership(member, plan);

        System.out.printf(
                "%s membership created for %s.%n",
                plan.getPlanName(),
                member.getName()
        );

        System.out.printf(
                "Fee: ₹%.2f.%n",
                membership.getFee()
        );

        System.out.println(
                "Status: Active."
        );

        return membership;
    }

    public static void main(String[] args) {

        Member asha =
                new Member("Asha");

        Member ravi =
                new Member("Ravi");

        Membership ashaMembership =
                buyMembership(
                        asha,
                        new QuarterlyPlan()
                );

        Membership raviMembership =
                buyMembership(
                        ravi,
                        new MonthlyPlan()
                );

        ashaMembership.checkIn();

        ashaMembership.freeze();

        ashaMembership.checkIn();

        raviMembership.expire();

        raviMembership.freeze();
    }
}