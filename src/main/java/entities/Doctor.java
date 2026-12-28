package entities;

    import jakarta.persistence.*;

    @Entity
    @Table(name = "doctors")
    public class Doctor {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @OneToOne(optional = false)
        @JoinColumn(name = "user_id", nullable = false, unique = true)
        private User user;

        @ManyToOne(optional = false)
        @JoinColumn(name = "specialization_id", nullable = false)
        private Specialization specialization;

        public Doctor() {
        }

        public Doctor(User user, Specialization specialization) {
            this.user = user;
            this.specialization = specialization;
        }

        public Integer getId() {
            return id;
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }

        public Specialization getSpecialization() {
            return specialization;
        }

        public void setSpecialization(Specialization specialization) {
            this.specialization = specialization;
        }
    }

