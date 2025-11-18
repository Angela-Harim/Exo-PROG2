package entity;



import java.time.Instant;


public class GradeHistory {
    private Instant start;
    private double newValue;
    private String reason;

    public GradeHistory(Instant start, double newValue, String reason) {
        this.start = start;
        this.newValue = newValue;
        this.reason = reason;
    }

    public Instant getStart() {
        return start;
    }

    public double getNewValue() {
        return newValue;
    }

    public String getReason() {
        return reason;
    }
}
