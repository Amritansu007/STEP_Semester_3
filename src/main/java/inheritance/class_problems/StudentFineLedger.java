package inheritance.class_problems;

import java.util.Arrays;

public class StudentFineLedger {

    public static void main(String[] args) {

        StudentMember student =
                new StudentMember(
                        "STU5",
                        3,
                        "CSE"
                );

        student.chargeFine(100);

        System.out.println(
                "Total fine: "
                        + student.getTotalFine()
        );

        int[] history =
                student.getFineHistory();

        history[0] = 999;

        System.out.println(
                "Fine history: "
                        + Arrays.toString(
                                student.getFineHistory()
                        )
        );
    }
}