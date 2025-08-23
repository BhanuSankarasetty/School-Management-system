package school.exam;

public class ReportCard {
    private String studentId;
    private int totalMarks;

    public ReportCard(String studentId, int totalMarks) {
        this.studentId = studentId; this.totalMarks = totalMarks;
    }
    public void print() {
        System.out.println("Report Card for " + studentId + ": Total Marks = " + totalMarks);
    }
}
