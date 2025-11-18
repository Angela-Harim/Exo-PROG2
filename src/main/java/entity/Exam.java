package entity;

import java.time.Instant;
import java.util.List;

public class Exam {
    private int id;
    private String title;
    private Course course;
    private Instant date;
    private int coefficient;

    public Exam(int id, String title, Course course, Instant date, int coefficient) {
        this.id = id;
        this.title = title;
        this.course = course;
        this.date = date;
        this.coefficient = coefficient;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public Instant getDate() {
        return date;
    }

    public int getCoefficient() {
        return coefficient;
    }
}
