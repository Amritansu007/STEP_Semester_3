package inheritance.assignment_problems;

import java.util.Arrays;

public class GymMember {
    private static int nextMembershipNumber = 2000;

    final String membershipNumber;

    private String memberId;
    private int monthlyFee;
    private int sessionsAttended;

    private int[] lateFeeHistory;
    private int lateFeeCount;

    private int feesPaid;
    private String lastPaymentMode;

    public GymMember(int monthlyFee) {
        this.membershipNumber = "GYM-" + (++nextMembershipNumber);
        this.monthlyFee = monthlyFee;
        this.sessionsAttended = 0;
        this.lateFeeHistory = new int[10];
        this.lateFeeCount = 0;
        this.feesPaid = 0;
    }

    public GymMember(String memberId, int monthlyFee) {
        if (memberId == null || memberId.trim().length() < 4) {
            throw new IllegalArgumentException("Invalid member ID");
        }

        this.membershipNumber = "GYM-" + (++nextMembershipNumber);
        this.memberId = memberId;
        this.monthlyFee = monthlyFee;
        this.sessionsAttended = 0;
        this.lateFeeHistory = new int[10];
        this.lateFeeCount = 0;
        this.feesPaid = 0;
    }

    public void attendSession() {
        sessionsAttended++;
    }

    public int getSessionsAttended() {
        return sessionsAttended;
    }

    public String getMemberId() {
        return memberId;
    }

    public int getMonthlyFee() {
        return monthlyFee;
    }

    public String displayInfo() {
        return "Standard | Sessions: " + sessionsAttended;
    }

    protected void chargeLateFee(int amount) {
        if (lateFeeCount < lateFeeHistory.length) {
            lateFeeHistory[lateFeeCount] = amount;
            lateFeeCount++;
        }
    }

    public int[] getLateFeeHistory() {
        return Arrays.copyOf(lateFeeHistory, lateFeeCount);
    }

    public int getTotalLateFees() {
        int total = 0;

        for (int i = 0; i < lateFeeCount; i++) {
            total += lateFeeHistory[i];
        }

        return total;
    }

    public void payFee(int amount) {
        feesPaid += amount;
    }

    public void payFee(int amount, String mode) {
        lastPaymentMode = mode;
        payFee(amount);
    }

    public int getFeesPaid() {
        return feesPaid;
    }

    public static boolean isValidReferralCode(String code) {
        if (code == null || code.length() != 4) {
            return false;
        }

        return code.charAt(0) == 'G'
                && Character.isDigit(code.charAt(1))
                && Character.isDigit(code.charAt(2))
                && Character.isUpperCase(code.charAt(3));
    }

    public static int getMembersEnrolled() {
        return nextMembershipNumber - 2000;
    }

    public static String signUpBatch(String[] memberIds, int monthlyFee) {
        int signedUp = 0;
        int rejected = 0;

        for (String memberId : memberIds) {
            try {
                new GymMember(memberId, monthlyFee);
                signedUp++;
            } catch (IllegalArgumentException e) {
                rejected++;
            }
        }

        return "Signed up: " + signedUp + " | Rejected: " + rejected;
    }
}