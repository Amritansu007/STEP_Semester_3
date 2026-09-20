package inheritance.class_problems;

public class MembershipTree {

    static String classifyGeneration(LibraryMember member) {

        if (member instanceof HonorsStudentMember) {
            return "Multilevel descendant (3 generations deep)";
        }

        if (member instanceof FacultyMember) {
            return "Hierarchical sibling branch";
        }

        if (member instanceof StudentMember) {
            return "Student Member";
        }

        return "General Member";
    }

    static int getTotalBooksBorrowed(LibraryMember[] members) {

        int total = 0;

        for (LibraryMember member : members) {
            total += member.getBooksBorrowed();
        }

        return total;
    }

    public static void main(String[] args) {

        LibraryMember generalMember =
                new LibraryMember("STU1", 3);

        StudentMember studentMember =
                new StudentMember("STU2", 3, "CSE");

        HonorsStudentMember honorsMember =
                new HonorsStudentMember(
                        "STU3",
                        3,
                        "ECE",
                        2
                );

        FacultyMember facultyMember =
                new FacultyMember(
                        "FAC1",
                        5,
                        "Physics"
                );

        studentMember.borrowBook();
        studentMember.borrowBook();

        honorsMember.borrowBook();

        facultyMember.borrowBook();
        facultyMember.borrowBook();
        facultyMember.borrowBook();

        System.out.println(
                generalMember.displayInfo()
        );

        System.out.println(
                studentMember.displayInfo()
        );

        System.out.println(
                honorsMember.displayInfo()
        );

        System.out.println(
                facultyMember.displayInfo()
        );

        System.out.println(
                classifyGeneration(honorsMember)
        );

        System.out.println(
                classifyGeneration(facultyMember)
        );

        LibraryMember[] members = {
                studentMember,
                honorsMember,
                facultyMember
        };

        System.out.println(
                "Total books borrowed: "
                        + getTotalBooksBorrowed(members)
        );
    }
}