package io.github.nathanjrussell;

import java.util.ArrayList;

public record RecordCourse(
        int creditHours,
        int courseNum,
        String departmentCode,
        String courseTitle,
        String courseDescription,
        String instructorFirstName,
        String instructorLastName,
        ArrayList<String> stringArray
    ) {
    // Constructor

    public boolean equals(RecordCourse otherRecord) {
        if (this.courseNum != otherRecord.courseNum()) {
            return false;
        }
        if (this.departmentCode != otherRecord.departmentCode()) {
            return false;
        }
        return true;
    }



    @Override
    public String toString() {
        return "Course Information (" + departmentCode + "-" + courseNum + "):\n"
                + "\tDepartment: " + departmentCode + "\n"
                + "\tCourse Number: " + courseNum + "\n"
                + "\tCredit Hours: " + creditHours + "\n"
                + "\tTitle: " + courseTitle + "\n"
                + "\tDescription: " + courseDescription + "\n"
                + "\tInstructor: " + instructorFirstName + " " + instructorLastName + "\n"
                + "-".repeat(90) + "\n";
    }
}

