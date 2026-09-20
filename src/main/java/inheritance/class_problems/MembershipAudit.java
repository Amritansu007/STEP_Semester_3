package inheritance.class_problems;

public class MembershipAudit {

    private static int totalMembers = 0;
    private final String membershipCode;

    public MembershipAudit(String membershipCode) {
        this.membershipCode = membershipCode;
        totalMembers++;
    }

    public String getMembershipCode() {
        return membershipCode;
    }

    public static int getTotalMembers() {
        return totalMembers;
    }

    public static String generateCode(String prefix, int number) {
        return prefix + "-" + number;
    }

    public static String generateCode(String prefix, int number, String suffix) {
        return prefix + "-" + number + "-" + suffix;
    }

    static String auditMember(LibraryMember member) {

        if (member instanceof StudentMember) {
            return "Student member audited";
        }

        return "Regular member audited";
    }

    public static void main(String[] args) {

        LibraryMember member =
                new LibraryMember("LIB1", 3);

        StudentMember student =
                new StudentMember("STU1", 3, "CSE");

        MembershipAudit audit1 =
                new MembershipAudit(
                        generateCode("LIB", 101)
                );

        MembershipAudit audit2 =
                new MembershipAudit(
                        generateCode("STU", 202, "CSE")
                );

        System.out.println(
                "Code 1: " + audit1.getMembershipCode()
        );

        System.out.println(
                "Code 2: " + audit2.getMembershipCode()
        );

        System.out.println(
                "Total members: "
                        + MembershipAudit.getTotalMembers()
        );

        System.out.println(
                auditMember(member)
        );

        System.out.println(
                auditMember(student)
        );
    }
}