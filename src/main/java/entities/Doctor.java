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

        @Column(nullable = false)
        private String specialization;

        public Doctor() {
        }

        public Doctor(User user, String specialization) {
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

        public String getSpecialization() {
            return specialization;
        }

        public void setSpecialization(String specialization) {
            this.specialization = specialization;
        }
    }

