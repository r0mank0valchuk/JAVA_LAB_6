package ua.repo;

import ua.model.Student;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class StudentRepository extends GenericRepository<Student, Long> {

    private static final Logger LOGGER = Logger.getLogger(StudentRepository.class.getName());

    public StudentRepository() {
        super(Student::id);
    }


    public List<Student> findByLastName(String lastName) {
        LOGGER.info(() -> "Searching students by lastName=" + lastName);
        return storage.values().stream()
                .filter(s -> s.lastName().equalsIgnoreCase(lastName))
                .collect(Collectors.toList());
    }


    public List<Student> findByNameContains(String substring) {
        LOGGER.info(() -> "Searching students by name contains '" + substring + "'");
        String lower = substring.toLowerCase();
        return storage.values().stream()
                .filter(s -> s.firstName().toLowerCase().contains(lower)
                          || s.lastName().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public List<Student> findByAgeRange(int minAge, int maxAge) {
        LOGGER.info(() -> "Searching students by age range " + minAge + "-" + maxAge);
        return storage.values().stream()
                .filter(s -> s.age() >= minAge && s.age() <= maxAge)
                .collect(Collectors.toList());
    }

    public List<Student> findByGroupName(String groupName) {
        LOGGER.info(() -> "Searching students by group name=" + groupName);
        String lower = groupName.toLowerCase();
        return storage.values().stream()
                .filter(s -> s.group().name().toLowerCase().equals(lower))
                .collect(Collectors.toList());
    }


    public List<Student> findTopByGrade(int n) {
        LOGGER.info(() -> "Searching top " + n + " students by grade");
        return storage.values().stream()
                .sorted((s1, s2) -> Double.compare(s2.averageGrade(), s1.averageGrade()))
                .limit(n)
                .collect(Collectors.toList());
    }


    public double calculateAverageGrade() {
        LOGGER.info("Calculating average grade for all students");
        DoubleSummaryStatistics stats = storage.values().stream()
                .mapToDouble(Student::averageGrade)
                .summaryStatistics();
        return stats.getCount() == 0 ? 0.0 : stats.getAverage();
    }


    public long countWithGradeAbove(double threshold) {
        LOGGER.info(() -> "Counting students with grade > " + threshold);
        return storage.values().stream()
                .filter(s -> s.averageGrade() > threshold)
                .count();
    }
}
