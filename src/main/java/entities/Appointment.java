package entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments", uniqueConstraints = @UniqueConstraint(columnNames = {"doctor_id", "date_time"}))

public class Appointment {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @ManyToOne(optional = false)
        @JoinColumn(name = "user_id", nullable = false, unique = true)
        private User patient;

        @ManyToOne(optional = false)
        @JoinColumn(name = "doctor_id", nullable = false, unique = true)
        private Doctor doctor;

        @Column(name = "date_time", nullable = false)
        private LocalDateTime dateTime;

        @Column(nullable = false)
        private boolean completed;

        public Appointment() {
        }

        public Appointment(User patient, Doctor doctor, LocalDateTime dateTime) {
           this.patient = patient;
           this.doctor = doctor;
           this.dateTime = dateTime;
        }

    public Integer getId() {
        return id;
    }

    public User getPatient() {
        return patient;
    }

    public void setPatient(User patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", patient=" + patient +
                ", doctor=" + doctor +
                ", dateTime=" + dateTime +
                ", completed=" + completed +
                '}';
    }
}
