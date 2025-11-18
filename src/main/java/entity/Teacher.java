package entity;


import java.time.LocalDate;


public class Teacher extends User {
    public Teacher(int id, String lastName, String firstName, LocalDate birthdate, String email, String telephone,
                   String speciality) {
        super(id, lastName, firstName, birthdate, email, telephone);
        this.speciality = speciality;
    }

    private String speciality;

    public String getSpeciality() {
        return speciality;
    }
}
