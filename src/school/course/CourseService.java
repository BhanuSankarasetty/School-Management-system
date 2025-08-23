package school.course;
import school.teacher.Teacher;

public class CourseService {
    public void assignTeacher(Course c, Teacher t) {
        System.out.println("Course " + c.getTitle() + " assigned to " + t.getName());
    }
}
