package school.attendance;
import java.util.*;

public class AttendanceService {
    private Map<String, List<Attendance>> records = new HashMap<>();
    public void markAttendance(String studentId, Attendance att) {
        records.computeIfAbsent(studentId, k -> new ArrayList<>()).add(att);
        System.out.println("Attendance marked: " + att.getStatus());
    }
}
