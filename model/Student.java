package ua.model;

import java.util.Objects;

public record Student(
        Long id,
        String firstName,
        String lastName,
        int age,
        double averageGrade,
        Group group
) implements Comparable<Student> {

    public Student {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id must be > 0");
        }
        if (isBlank(firstName)) {
            throw new IllegalArgumentException("firstName must not be blank");
        }
        if (isBlank(lastName)) {
            throw new IllegalArgumentException("lastName must not be blank");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("age must be > 0");
        }
        if (averageGrade < 0 || averageGrade > 100) {
            throw new IllegalArgumentException("averageGrade must be between 0 and 100");
        }
        Objects.requireNonNull(group, "group must not be null");
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    @Override
    public int compareTo(Student other) {
        return this.id.compareTo(other.id);
    }

    @Override
    public String toString() {
        return "Student{id=" + id +
                ", firstName='" + firstName + "'" +
                ", lastName='" + lastName + "'" +
                ", age=" + age +
                ", averageGrade=" + averageGrade +
                ", group=" + group.name() +
                "}";
    }
}
