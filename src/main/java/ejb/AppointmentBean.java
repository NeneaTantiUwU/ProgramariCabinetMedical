package ejb;

import entities.Appointment;
import entities.Doctor;
import entities.User;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class AppointmentBean {

    private static final LocalTime START = LocalTime.of(9, 0);
    private static final LocalTime END = LocalTime.of(17, 0);
    private static final int SLOT_MINUTES = 30;

    @PersistenceContext
    private EntityManager entityManager;

    public List<LocalTime> findFreeSlots(Integer doctorId, LocalDate date) {
        List<LocalTime> freeSlots = new ArrayList<>();

        if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return freeSlots;
        }

        List<LocalDateTime> booked = entityManager.createQuery(
                        "SELECT a.dateTime FROM Appointment a "
                                + "WHERE a.doctor.id = :doctorId "
                                + "AND a.dateTime >= :dayStart AND a.dateTime < :dayEnd", LocalDateTime.class)
                .setParameter("doctorId", doctorId)
                .setParameter("dayStart", date.atStartOfDay())
                .setParameter("dayEnd", date.plusDays(1).atStartOfDay())
                .getResultList();

        LocalDateTime now = LocalDateTime.now();

        for (LocalTime time = START; time.isBefore(END); time = time.plusMinutes(SLOT_MINUTES)) {
            LocalDateTime slot = date.atTime(time);

            if (slot.isAfter(now) && !booked.contains(slot)) {
                freeSlots.add(time);
            }
        }
        return freeSlots;
    }

    public boolean bookHour(Integer doctorId, Integer patientId, LocalDateTime dateTime){

        List<LocalTime> freeHours = findFreeSlots(doctorId, dateTime.toLocalDate());

        if (!freeHours.contains(dateTime.toLocalTime())) {
            return false;
        }

        User patient = entityManager.find(User.class, patientId);
        Doctor doctor = entityManager.find(Doctor.class, doctorId);

        if (patient == null || doctor == null) {
            return false;
        }

        entityManager.persist(new Appointment(patient, doctor, dateTime));
        return true;
    }
}
