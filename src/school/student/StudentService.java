package school.student;

public class StudentService {
    private StudentRepository repo = new StudentRepository();
    public void enroll(Student s) {
        repo.save(s);
        System.out.println("Student " + s.getName() + " enrolled in section " + s.getSection());
    }
}