package entity;



import java.time.LocalDate;


public abstract class User {
    private int id;
    private String lastName;
    private String firstName;
    private LocalDate birthdate;
    private String email;
    private String phone;

    public User(int id, String lastName, String firstName, LocalDate birthdate, String email, String phone) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthdate = birthdate;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
