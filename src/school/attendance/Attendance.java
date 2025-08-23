package school.attendance;

import java.util.*;

public class Attendance {
    public enum Status { PRESENT, ABSENT }
    private String id;
    private Date date;
    private Status status;

    public Attendance(String id, Date date, Status status) {
        this.id = id; this.date = date; this.status = status;
    }
    public Status getStatus() { return status; }
}