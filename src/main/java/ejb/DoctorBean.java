package ejb;

import commons.DoctorDto;
import entities.Doctor;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class DoctorBean {

    @PersistenceContext
    private EntityManager entityManager;

    public List<DoctorDto> findAll(){
        List<Doctor> doctors = entityManager.createQuery(
                        "SELECT u FROM Doctor u ORDER BY u.user.firstName, u.user.lastName", Doctor.class)
                .getResultList();

        return toDto(doctors);
    }

    public List<DoctorDto> findBySpecialization(Integer specializationId){
        List<Doctor> doctors = entityManager.createQuery(
                        "SELECT d FROM Doctor d WHERE d.specialization.id = :specializationId "
                                + "ORDER BY d.user.lastName, d.user.firstName", Doctor.class)
                .setParameter("specializationId", specializationId)
                .getResultList();

        return toDto(doctors);
    }

    public DoctorDto findById(Integer doctorId) {
        Doctor doctor = entityManager.find(Doctor.class, doctorId);

        if (doctor == null) {
            return null;
        }

        return toDto(doctor);
    }

    private DoctorDto toDto(Doctor d) {
        return new DoctorDto(
                d.getId(),
                d.getUser().getFirstName(),
                d.getUser().getLastName(),
                d.getSpecialization().getSpecializationName());
    }

    private List<DoctorDto> toDto(List<Doctor> doctors) {
        List<DoctorDto> result = new ArrayList<>();
        for (Doctor d : doctors) {
            result.add(toDto(d));
        }
        return result;
    }
}
