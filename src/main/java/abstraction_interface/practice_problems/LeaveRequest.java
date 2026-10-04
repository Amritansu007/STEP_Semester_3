package abstraction_interface.practice_problems;

public class LeaveRequest {

    public enum Status {
        PENDING,
        APPROVED,
        REJECTED
    }

    private Employee employee;
    private String startDate;
    private String endDate;
    private Status status;

    public LeaveRequest(
            Employee employee,
            String startDate,
            String endDate) {

        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = Status.PENDING;
    }

    public Employee getEmployee() {
        return employee;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public Status getStatus() {
        return status;
    }

    public void approve() {
        if (status != Status.PENDING) {
            System.out.println(
                    "Cannot approve a request that is already "
                            + status + "."
            );
            return;
        }

        status = Status.APPROVED;
    }

    public void reject() {
        if (status != Status.PENDING) {
            System.out.println(
                    "Cannot reject a request that is already "
                            + status + "."
            );
            return;
        }

        status = Status.REJECTED;
    }

    public void changeToPending() {
        if (status != Status.PENDING) {
            System.out.println(
                    "Cannot change leave request status from "
                            + status + " to Pending."
            );
            return;
        }

        status = Status.PENDING;
    }
}