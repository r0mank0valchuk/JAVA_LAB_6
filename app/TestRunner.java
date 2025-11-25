package ua.app;

import ua.model.Group;
import ua.model.Student;
import ua.repo.GroupRepository;
import ua.repo.StudentRepository;
import ua.util.LoggerUtil;

import java.util.List;
import java.util.logging.Logger;

public class TestRunner {

    private static final Logger LOGGER = Logger.getLogger(TestRunner.class.getName());

    public static void main(String[] args) {
        LoggerUtil.configureGlobalLogging();
        LOGGER.info("=== Starting Lab 6 TestRunner ===");

        testStudentRepositorySearch();
        testGroupRepositorySearch();

        LOGGER.info("=== Lab 6 TestRunner finished ===");
    }

    private static void testStudentRepositorySearch() {
        LOGGER.info("testStudentRepositorySearch...");
        StudentRepository repo = new StudentRepository();

        Group g1 = new Group(1L, "CS-101");
        Group g2 = new Group(2L, "CS-102");

        Student s1 = new Student(10L, "Nastia", "Kosh", 20, 89.5, g1);
        Student s2 = new Student(11L, "Oleg", "Koshovyi", 22, 92.0, g1);
        Student s3 = new Student(12L, "Anna", "Shevchenko", 19, 75.0, g2);

        repo.add(s1);
        repo.add(s2);
        repo.add(s3);

        List<Student> shevchenko = repo.findByLastName("Shevchenko");
        assertTrue(shevchenko.size() == 1 && shevchenko.get(0).equals(s3),
                "findByLastName should find exactly Anna Shevchenko");

        List<Student> ageRange = repo.findByAgeRange(20, 25);
        assertTrue(ageRange.size() == 2,
                "findByAgeRange 20-25 should return 2 students");

        double avg = repo.calculateAverageGrade();
        assertTrue(avg > 80 && avg < 90, "Average grade should be between 80 and 90");
    }

    private static void testGroupRepositorySearch() {
        LOGGER.info("testGroupRepositorySearch...");
        GroupRepository repo = new GroupRepository();

        Group g1 = new Group(1L, "CS-101");
        Group g2 = new Group(2L, "MATH-201");
        Group g3 = new Group(3L, "CS-201");

        repo.add(g1);
        repo.add(g2);
        repo.add(g3);

        List<Group> csGroups = repo.findByNameContains("CS-");
        assertTrue(csGroups.size() == 2, "Two groups should contain 'CS-' in name");

        List<String> names = repo.getAllGroupNames();
        assertTrue(names.size() == 3, "There should be 3 group names in total");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            LOGGER.severe("TEST FAILED: " + message);
        } else {
            LOGGER.info("TEST PASSED: " + message);
        }
    }
}
