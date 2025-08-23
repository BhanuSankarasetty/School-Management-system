package school.finance;

public class Invoice {
    public enum Status { PENDING, PAID }
    private String id;
    private String studentId;
    private double amount;
    private Status status = Status.PENDING;

    public Invoice(String id, String studentId, double amount) {
        this.id = id; this.studentId = studentId; this.amount = amount;
    }
    public void pay(double amt) {
        if (amt >= amount) status = Status.PAID;
    }
    public Status getStatus() { return status; }
}
