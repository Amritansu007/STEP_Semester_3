package inheritance.class_problems;

public class WeeklyCirculationReport {

    static String batchPrint(LibraryMember[] members) {

        StringBuilder report = new StringBuilder();

        for (LibraryMember member : members) {

            report.append(member.displayInfo());

            if (member instanceof StudentMember) {

                StudentMember student =
                        (StudentMember) member;

                report.append(" [Course via downcast: ")
                        .append(student.getCourse())
                        .append("]");
            }

            report.append(" | ");
        }

        return report.toString();
    }

    public static void main(String[] args) {

        LibraryMember generalMember =
                new LibraryMember("LB5", 3);

        StudentMember studentMember =
                new StudentMember("STU6", 3, "ECE");

        LibraryMember[] members = {
                generalMember,
                studentMember
        };

        System.out.println(
                batchPrint(members)
        );
    }
}