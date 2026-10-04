package abstraction_interface.practice_problems;

public class LeaveManagementSystem {

    public static LeaveRequest submitLeave(
            Employee employee,
            String startDate,
            String endDate,
            int days) {

        if (!employee.isLeaveAllowed(days)) {
            System.out.println(
                    "Leave request rejected for "
                            + employee.getName()
            );
            return null;
        }

        LeaveRequest request =
                new LeaveRequest(
                        employee,
                        startDate,
                        endDate
                );

        System.out.println(
                "Leave request submitted for "
                        + employee.getName()
                        + " (" + startDate
                        + "-" + endDate + ")."
        );

        System.out.println(
                "Status: " + request.getStatus()
        );

        return request;
    }

    public static void reviewAndApprove(
            LeaveRequest request) {

        request.approve();

        System.out.println(
                request.getEmployee().getName()
                        + "'s leave request ("
                        + request.getStartDate()
                        + "-"
                        + request.getEndDate()
                        + ") approved."
        );

        System.out.println(
                "Status: " + request.getStatus()
        );
    }

    public static void reviewAndReject(
            LeaveRequest request) {

        request.reject();

        System.out.println(
                request.getEmployee().getName()
                        + "'s leave request ("
                        + request.getStartDate()
                        + "-"
                        + request.getEndDate()
                        + ") rejected."
        );

        System.out.println(
                "Status: " + request.getStatus()
        );
    }

    public static void main(String[] args) {

        Employee john =
                new FullTimeEmployee("John");

        Employee jane =
                new PartTimeEmployee("Jane");

        LeaveRequest johnRequest =
                submitLeave(
                        john,
                        "Jan 1",
                        "Jan 5",
                        5
                );

        reviewAndApprove(johnRequest);

        LeaveRequest janeRequest =
                submitLeave(
                        jane,
                        "Feb 10",
                        "Feb 11",
                        2
                );

        reviewAndReject(janeRequest);

        johnRequest.changeToPending();
    }
}