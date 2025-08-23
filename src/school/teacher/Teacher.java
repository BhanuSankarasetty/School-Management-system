package school.teacher;

public class Teacher {
    private String id;
    private String name;
    private String subject;

    public Teacher(String id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }
    public String getName() { return name; }
    public String getSubject() { return subject; }
}