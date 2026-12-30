package ejb;

import commons.UserDto;
import entities.Doctor;
import entities.Specialization;
import entities.User;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;

import java.util.Map;

@Stateless
public class UserBean {

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private Pbkdf2PasswordHash passwordHash;

    @PostConstruct
    public void init() {
        passwordHash.initialize(Map.of("Pbkdf2PasswordHash.Iterations", "600000"));
    }

    public boolean emailExists(String email) {
        Long count = entityManager.createQuery(
                        "SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }

    public void registerPatient(String firstName, String lastName, String email, String password) {
        String hash = passwordHash.generate(password.toCharArray());
        entityManager.persist(new User(firstName, lastName, email, hash));
    }

    public void registerDoctor(String firstName, String lastName, String email, String password, Integer specializationId) {
        Specialization specialization = entityManager.find(Specialization.class, specializationId);
        if (specialization == null) {
            throw new IllegalArgumentException("Specializarea nu exista");
        }
        String hash = passwordHash.generate(password.toCharArray());
        User user = new User(firstName, lastName, email, hash);
        entityManager.persist(user);
        entityManager.persist(new Doctor(user, specialization));
    }

    public UserDto login(String email, String password) {
        User user = entityManager.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                .setParameter("email", email)
                .getResultStream().findFirst().orElse(null);

        if (user == null || !passwordHash.verify(password.toCharArray(), user.getPassword())) {
            return null;
        }
        return new UserDto(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
    }
}
