package school.teacher;

public class TeacherService {
    public void assignCourse(Teacher t, String course) {
        System.out.println("Teacher " + t.getName() + " assigned to " + course);
    }
}