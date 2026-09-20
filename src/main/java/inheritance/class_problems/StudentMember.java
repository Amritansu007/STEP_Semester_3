package inheritance.class_problems;

public class StudentMember extends LibraryMember {

    private String course;
    private int[] fineHistory;
    private int fineCount;

    public StudentMember(
            String memberId,
            int borrowLimit,
            String course) {

        super(memberId, borrowLimit);

        this.course = course;
        this.fineHistory = new int[10];
        this.fineCount = 0;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    protected void chargeFine(int amount) {

        int discountedAmount = amount / 2;

        super.chargeFine(discountedAmount);

        if (fineCount < fineHistory.length) {
            fineHistory[fineCount] = discountedAmount;
            fineCount++;
        }
    }

    public int[] getFineHistory() {

        int[] history =
                new int[fineCount];

        System.arraycopy(
                fineHistory,
                0,
                history,
                0,
                fineCount
        );

        return history;
    }

    @Override
    public String displayInfo() {
        return "Student Member | Course: "
                + course
                + " | Books Borrowed: "
                + getBooksBorrowed();
    }
}