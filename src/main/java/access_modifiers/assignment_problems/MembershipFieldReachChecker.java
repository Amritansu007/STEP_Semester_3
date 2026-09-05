package access_modifiers.assignment_problems;

public class MembershipFieldReachChecker {

    static String classifyAccess(String fieldModifier, String accessorContext) {

        switch (fieldModifier) {
            case "private":
                return accessorContext.equals("SAME_CLASS") ? "ALLOWED" : "DENIED";

            case "default":
                return accessorContext.equals("SAME_CLASS") ||
                       accessorContext.equals("SAME_PACKAGE")
                       ? "ALLOWED" : "DENIED";

            case "protected":
                return accessorContext.equals("SAME_CLASS") ||
                       accessorContext.equals("SAME_PACKAGE")
                       ? "ALLOWED" : "DENIED";

            case "public":
                return "ALLOWED";

            default:
                return "DENIED";
        }
    }

    static String summarizeByModifier(String[][] attempts) {

        String[] modifiers = {"private", "default", "protected", "public"};
        int[] allowed = new int[4];
        int[] denied = new int[4];

        for (String[] attempt : attempts) {
            String modifier = attempt[0];
            String context = attempt[1];

            int index = -1;

            for (int i = 0; i < modifiers.length; i++) {
                if (modifiers[i].equals(modifier)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                continue;
            }

            if (classifyAccess(modifier, context).equals("ALLOWED")) {
                allowed[index]++;
            } else {
                denied[index]++;
            }
        }

        return "private: " + allowed[0] + " allowed / " + denied[0] + " denied"
                + " | default: " + allowed[1] + " allowed / " + denied[1] + " denied"
                + " | protected: " + allowed[2] + " allowed / " + denied[2] + " denied"
                + " | public: " + allowed[3] + " allowed / " + denied[3] + " denied";
    }

    static class LibraryMember {

        private String membershipPin;
        String branchCode;
        protected double finesOwed;
        public String displayName;

        LibraryMember(String membershipPin, String branchCode,
                      double finesOwed, String displayName) {
            this.membershipPin = membershipPin;
            this.branchCode = branchCode;
            this.finesOwed = finesOwed;
            this.displayName = displayName;
        }
    }

    public static void main(String[] args) {

        System.out.println(
            classifyAccess("private", "SAME_CLASS")
        );

        System.out.println(
            classifyAccess("protected", "DIFFERENT_PACKAGE")
        );

        String[][] attempts = {
            {"private", "SAME_CLASS"},
            {"private", "SAME_PACKAGE"},
            {"default", "SAME_PACKAGE"},
            {"default", "DIFFERENT_PACKAGE"},
            {"protected", "SAME_PACKAGE"},
            {"protected", "SAME_CLASS"},
            {"public", "DIFFERENT_PACKAGE"}
        };

        System.out.println(
            summarizeByModifier(attempts)
        );
    }
}