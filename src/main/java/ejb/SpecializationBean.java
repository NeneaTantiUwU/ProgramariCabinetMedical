package ejb;

import commons.SpecializationDto;
import entities.Specialization;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class SpecializationBean {

    @PersistenceContext
    private EntityManager entityManager;

    public List<SpecializationDto> findAll(){
        List<Specialization> specializations = entityManager.createQuery(
                "SELECT u FROM Specialization u ORDER BY u.specializationName", Specialization.class)
                .getResultList();

        List<SpecializationDto> result = new ArrayList<>();

        for (Specialization s : specializations) {
            result.add(new SpecializationDto(s.getId(), s.getSpecializationName()));
        }
        return result;
    }
}

