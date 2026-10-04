package abstraction_interface.assignment_problems;

import java.util.HashSet;
import java.util.Set;

public class Notice {

    private String title;
    private Set<String> targetDepartments;

    public Notice(
            String title,
            Set<String> targetDepartments) {

        this.title = title;
        this.targetDepartments =
                new HashSet<>(targetDepartments);
    }

    public String getTitle() {
        return title;
    }

    public Set<String> getTargetDepartments() {
        return targetDepartments;
    }

    public boolean isValid() {
        return title != null
                && !title.trim().isEmpty()
                && !targetDepartments.isEmpty();
    }
}