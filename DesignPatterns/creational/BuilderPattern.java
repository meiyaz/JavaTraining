package creational;

class StudentProfile {
    private final String name;
    private final String email;
    private final String track;
    private final int experience;

    private StudentProfile(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.track = builder.track;
        this.experience = builder.experience;
    }

    public static class Builder {
        private final String name;
        private String email = "na@example.com";
        private String track = "CoreJava";
        private int experience = 0;

        public Builder(String name) {
            this.name = name;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder track(String track) {
            this.track = track;
            return this;
        }

        public Builder experience(int experience) {
            this.experience = experience;
            return this;
        }

        public StudentProfile build() {
            return new StudentProfile(this);
        }
    }

    @Override
    public String toString() {
        return "StudentProfile{name='" + name + "', email='" + email + "', track='" + track
            + "', experience=" + experience + "}";
    }
}

public class BuilderPattern {
    public static void main(String[] args) {
        StudentProfile profile = new StudentProfile.Builder("Asha")
            .email("asha@training.com")
            .track("SpringBoot")
            .experience(2)
            .build();

        System.out.println(profile);
    }
}
