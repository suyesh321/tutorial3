class Member {
    protected String name;

    public Member(String name) {
        this.name = name;
    }

    public void displayBorrowingLimit() {
        System.out.println("Standard Member limit: 2 books.");
    }
}

class StudentMember extends Member {
    public StudentMember(String name) {
        super(name);
    }

    @Override
    public void displayBorrowingLimit() {
        System.out.println("Student Member [" + name + "] Limit: 5 books.");
    }
}

class TeacherMember extends Member {
    public TeacherMember(String name) {
        super(name);
    }

    @Override
    public void displayBorrowingLimit() {
        System.out.println("Teacher Member [" + name + "] Limit: 15 books (Extended Period).");
    }
}