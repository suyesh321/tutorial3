public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Suyesh Raj Pandey", 42, "Network Technology");
        s1.displayProfile();
        s1.setRollNumber(45);
        System.out.println("Modified Roll: " + s1.getRollNumber());
        System.out.println();

        Teacher t = new Teacher("Dr. Roshan", 75000, "Network Security");
        AdminStaff admin = new AdminStaff("Sita Thapa", 45000, "Finance");
        t.displayDetails();
        admin.displayDetails();
        System.out.println();

        CourseStudent cStudent = new CourseStudent("Rohan Shrestha");
        Course course1 = new Course("NTC-101", "Intro to Networks");
        Course course2 = new Course("CYB-102", "Ethical Hacking");
        cStudent.registerCourse(course1);
        cStudent.registerCourse(course2);
        cStudent.displayRegisteredCourses();
        System.out.println();

        Undergraduate ug = new Undergraduate();
        ug.name = "Binod";
        System.out.println("Student Name: " + ug.name);
        System.out.println("Undergraduate Fee: Rs " + ug.calculateFee());
        System.out.println();
        Graduate grad = new Graduate();
        grad.name = "Pooja";
        System.out.println("Student Name: " + grad.name);
        System.out.println("Graduate Fee: Rs " + grad.calculateFee());

        ResultProcessor eng = new EngineeringDepartment();
        ResultProcessor mgmt = new ManagementDepartment();
        eng.processGrade( 85);
        mgmt.processGrade(72);
        System.out.println();

        Member m1 = new StudentMember("Kiran");
        Member m2 = new TeacherMember("Prof. Mishra");
        m1.displayBorrowingLimit();
        m2.displayBorrowingLimit();
        System.out.println();

        EngineeringAttendance eng1 = new EngineeringAttendance();
        double engResult = eng1.calculateAttendance(32, 40); // 32 days present out of 40 total days
        System.out.println("Engineering Attendance: " + engResult + "%");
        MedicalAttendance med = new MedicalAttendance();
        double medResult = med.calculateAttendance(45, 50); // 45 days present out of 50 total days
        System.out.println("Medical Attendance: " + medResult + "%");

        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();
        email.sendNotification("Admission Confirmed", "suyesh@email.com");
        sms.sendNotification("Class at 10 AM", "+9779800000000");
        System.out.println();

        MeritScholarship meritStudent = new MeritScholarship("Suyesh", 3.75);
        System.out.println("Student: " + meritStudent.studentName);
        System.out.println("Eligible for Merit Scholarship: " + meritStudent.checkEligibility());
        System.out.println();
        NeedBasedScholarship needStudent = new NeedBasedScholarship("Anil", 30000);
        System.out.println("Student: " + needStudent.studentName);
        System.out.println("Eligible for Need-Based Scholarship: " + needStudent.checkEligibility());
    }
}
//trying to push the code to github
