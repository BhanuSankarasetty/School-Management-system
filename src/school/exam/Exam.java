package school.exam;

import java.util.*;

public class Exam {
    public enum Type { MIDTERM, FINAL, QUIZ }
    private String id;
    private Type type;
    private Date date;
    private Map<String,Integer> results = new HashMap<>();

    public Exam(String id, Type type, Date date) {
        this.id = id; this.type = type; this.date = date;
    }
    public void recordResult(String studentId, int marks) {
        results.put(studentId, marks);
    }
    public Integer getResult(String studentId) {
        return results.get(studentId);
    }
}