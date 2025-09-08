package io.github.nathanjrussell;

public class OriginalCourse {
    private final int creditHours;
    private final int courseNum;
    private final String departmentCode;
    private final String courseTitle;
    private final String courseDescription;
    private final String instructorFirstName;
    private final String instructorLastName;

    // Constructor
    public OriginalCourse(
            int creditHours,
            int courseNum,
            String departmentCode,
            String courseTitle,
            String courseDescription,
            String instructorFirstName,
            String instructorLastName
    ) {
        this.creditHours = creditHours;
        this.courseNum = courseNum;
        this.departmentCode = departmentCode;
        this.courseTitle = courseTitle;
        this.courseDescription = courseDescription;
        this.instructorFirstName = instructorFirstName;
        this.instructorLastName = instructorLastName;
    }

    // Getters
    public int getCreditHours() {
        return creditHours;
    }

    public int getCourseNum() {
        return courseNum;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public String getCourseDescription() {
        return courseDescription;
    }

    public String getInstructorFirstName() {
        return instructorFirstName;
    }

    public String getInstructorLastName() {
        return instructorLastName;
    }

    // toString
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

