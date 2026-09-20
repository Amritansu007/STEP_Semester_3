package inheritance.assignment_problems;

public class MonthlyAttendanceAnnouncer {

    public static String batchPrint(GymMember[] members) {
        StringBuilder result = new StringBuilder();

        for (GymMember member : members) {
            result.append(member.displayInfo()).append(" | ");

            if (member instanceof PremiumMember) {
                PremiumMember premium = (PremiumMember) member;
                premium.getTrainerName();
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        GymMember[] members = {
            new GymMember("MEM6", 1000),
            new PremiumMember("MEM7", 2000, "Coach Riya")
        };

        System.out.println(batchPrint(members));

        GymMember plain = new GymMember("MEM8", 1000);

        if (plain instanceof PremiumMember) {
            PremiumMember premium = (PremiumMember) plain;
            System.out.println(premium.getTrainerName());
        }
    }
}