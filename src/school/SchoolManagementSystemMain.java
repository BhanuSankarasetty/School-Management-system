package school;

import school.student.*;
import school.teacher.*;
import school.course.*;
import school.attendance.*;
import school.exam.*;
import school.finance.*;
import school.library.*;

import java.util.*;

public class SchoolManagementSystemMain {
    public static void main(String[] args) {
        // Students
        Student s1 = new Student("S1","Alice","A");
        StudentService studentService = new StudentService();
        studentService.enroll(s1);

        // Teacher + Course
        Teacher t1 = new Teacher("T1","Dr. Smith","Math");
        Course c1 = new Course("MATH101","Calculus",t1);
        new CourseService().assignTeacher(c1, t1);

        // Attendance
        AttendanceService attService = new AttendanceService();
        attService.markAttendance(s1.getId(),
            new Attendance("A1", new Date(), Attendance.Status.PRESENT));

        // Exam
        Exam exam = new Exam("EX1", Exam.Type.MIDTERM, new Date());
        exam.recordResult(s1.getId(), 90);
        System.out.println("Exam result Alice: " + exam.getResult(s1.getId()));

        // Finance
        Invoice inv = new Invoice("I1", s1.getId(), 500);
        inv.pay(500);
        System.out.println("Invoice status: " + inv.getStatus());

        // Library
        Book b1 = new Book("B1","Effective Java","Joshua Bloch");
        b1.borrow();
        System.out.println("Book borrowed: " + b1.getTitle() +
                           " (Available: " + b1.isAvailable() + ")");
    }
}
