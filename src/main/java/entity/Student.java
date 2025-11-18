package entity;



import java.time.Instant;
import java.time.LocalDate;
import java.util.Comparator;


public class Student extends User {
    private String group;
    private Tutor tutor;
    public Student(int id, String lastName, String firstName, LocalDate birthdate, String email, String telephone,
                   String group, Tutor tutor) {
        super(id, lastName, firstName, birthdate, email, telephone);
        this.group = group;
        this.tutor = tutor;
    }

    public String getGroup() {
        return group;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public double getExamGrade(Exam exam, Instant t) {
        return exam.getGrades()
                .stream()
                .filter(grade -> grade.getStudent().equals(this))
                .findFirst()
                .map(grade -> grade.getGradeHistories().stream()
                        .filter(history -> history.getStart().isBefore(t))
                        .max(Comparator.comparing(GradeHistory::getStart))
                        .map(GradeHistory::getNewValue)
                        .orElse(grade.getInitialValue()))
                .orElse(0.0);
    }

    public double getCourseGrade(Course course, Instant t) {
        return getWeightedAverage(course, t) / getSumOfExamCoefficient(course);
    }

    private static int getSumOfExamCoefficient(Course course) {
        return course.getExams()
                .stream()
                .mapToInt(Exam::getCoefficient)
                .sum();
    }

    private double getWeightedAverage(Course course, Instant t) {
        return course.getExams()
                .stream()
                .mapToDouble(exam -> getExamGrade(exam, t) * exam.getCoefficient())
                .sum();
    }
}
