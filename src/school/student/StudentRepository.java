package school.student;
import java.util.*;

public class StudentRepository {
    private Map<String, Student> students = new HashMap<>();
    public void save(Student s) { students.put(s.getId(), s); }
    public Student find(String id) { return students.get(id); }
}
