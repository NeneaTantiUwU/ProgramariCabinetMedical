package commons;

import java.io.Serializable;

public class DoctorDto {

    private final Integer id;
    private final String firstName;
    private final String lastName;
    private final String specializationName;

    public DoctorDto(Integer id, String firstName, String lastName, String specializationName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specializationName = specializationName;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSpecializationName() {
        return specializationName;
    }
}
