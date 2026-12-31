package commons;

import java.time.LocalDateTime;

public class AppointmentDto {

    private final Integer id;
    private final String patientName;
    private final String doctorName;
    private final LocalDateTime dateTime;
    private final boolean completed;

    public AppointmentDto(Integer id, String patientName, String doctorName, LocalDateTime dateTime, boolean completed) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.dateTime = dateTime;
        this.completed = completed;
    }

    public Integer getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }
    public String getDoctorName() {
        return doctorName;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public boolean isCompleted()
    {
        return completed;
    }
}
