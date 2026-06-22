import java.util.ArrayList;
import java.util.List;

class Course {
    private String courseCode;
    private String courseName;

    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    public String getDetails() {
        return courseCode + " - " + courseName;
    }
}

class CourseStudent {
    private String name;
    private List<Course> registeredCourses; // List to maintain multiple courses

    public CourseStudent(String name) {
        this.name = name;
        this.registeredCourses = new ArrayList<>();
    }

    public void registerCourse(Course course) {
        registeredCourses.add(course);
    }

    public void displayRegisteredCourses() {
        System.out.println("Courses registered by " + name + ":");
        if (registeredCourses.isEmpty()) {
            System.out.println("No courses registered.");
        } else {
            for (Course c : registeredCourses) {
                System.out.println("- " + c.getDetails());
            }
        }
    }
}