package entity;


import java.time.LocalDate;


public class Tutor extends User{
    public Tutor(int id, String lastName, String firstName, LocalDate birthdate, String email, String telephone,
                 String relationToStudent) {
        super(id, lastName, firstName, birthdate, email, telephone);
        this.relationToStudent = relationToStudent;
    }
    private String relationToStudent;

    public String getRelationToStudent() {
        return relationToStudent;
    }
}
