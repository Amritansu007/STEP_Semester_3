package inheritance.class_problems;

public class LibraryMembershipFoundation {

    public static void main(String[] args) {

        // Test invalid member ID
        try {

            LibraryMember member =
                    new LibraryMember("LB1", 3);

            System.out.println("Member created");

        } catch (IllegalArgumentException e) {

            System.out.println("Construction rejected");
        }


        // Test StudentMember inheritance
        StudentMember student =
                new StudentMember("STU10", 3, "CSE");

        student.borrowBook();
        student.borrowBook();

        System.out.println(
                "Books borrowed: "
                        + student.getBooksBorrowed()
        );


        // Test batch enrollment
        String[] memberIds = {
                "STU1",
                "LB1",
                "STU2",
                " ",
                "STU3"
        };

        System.out.println(
                LibraryMember.enrollBatch(memberIds, 3)
        );
    }
}