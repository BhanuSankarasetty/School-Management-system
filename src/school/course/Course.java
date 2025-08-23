package school.course;
import school.teacher.Teacher;

public class Course {
    private String code;
    private String title;
    private Teacher teacher;

    public Course(String code, String title, Teacher teacher) {
        this.code = code; this.title = title; this.teacher = teacher;
    }
    public String getTitle() { return title; }
}
