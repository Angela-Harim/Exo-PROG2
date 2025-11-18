package entity;


import java.util.List;

public class Grade {
    private Student student;
    private Exam exam;
    private double initialValue;
    private List<GradeHistory> gradeHistories;

    public Grade(Student student, Exam exam, double initialValue, List<GradeHistory> gradeHistories) {
        this.student = student;
        this.exam = exam;
        this.initialValue = initialValue;
        this.gradeHistories = gradeHistories;
    }

    public Student getStudent() {
        return student;
    }

    public Exam getExam() {
        return exam;
    }

    public double getInitialValue() {
        return initialValue;
    }

    public List<GradeHistory> getGradeHistories() {
        return gradeHistories;
    }
}
