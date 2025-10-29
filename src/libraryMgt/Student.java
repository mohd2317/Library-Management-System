package libraryMgt;

public class Student {
    private String name;
    private String studentId;

    public Student(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public String getSudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return String.format("Student ID: %s, Name: %s", studentId, name);
    }
}
