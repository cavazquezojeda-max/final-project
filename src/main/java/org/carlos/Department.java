package org.carlos;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.carlos.util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    private String departmentName;

    @Getter
    private static int nextId = 1;

    /**
     * Creates a department. If the name is invalid, every field stays null
     * @param departmentName the name, letters and spaces only
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    /**
     * Checks if a department name only contains letters and spaces
     * @param departmentName the name to check
     * @return true if the name is valid
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return false;
        }

        for (char c : departmentName.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }

    /**
     * Updates the name only if the new one is valid
     * @param departmentName the new name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
