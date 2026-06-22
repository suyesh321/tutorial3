class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee: " + name + ", Salary: $" + salary);
    }
}

class Teacher extends Employee {
    private String subject;

    public Teacher(String name, double salary, String subject) {
        super(name, salary);
        this.subject = subject;
    }

    @Override
    public void displayDetails() {
        System.out.println("Teacher: " + name + ", Subject: " + subject + ", Salary: $" + salary);
    }
}

class AdminStaff extends Employee {
    private String department;

    public AdminStaff(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    @Override
    public void displayDetails() {
        System.out.println("Admin Staff: " + name + ", Department: " + department + ", Salary: $" + salary);
    }
}