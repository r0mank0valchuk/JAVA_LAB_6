package ua.app;

import ua.model.Group;
import ua.model.Student;
import ua.repo.GroupRepository;
import ua.repo.StudentRepository;
import ua.util.LoggerUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerUtil.configureGlobalLogging();
        LOGGER.info("=== Starting Lab 6 Demo (Stream API) ===");

        StudentRepository studentRepo = new StudentRepository();
        GroupRepository groupRepo = new GroupRepository();

        Group g1 = new Group(1L, "CS-101");
        Group g2 = new Group(2L, "CS-102");
        Group g3 = new Group(3L, "CS-201");

        groupRepo.add(g1);
        groupRepo.add(g2);
        groupRepo.add(g3);

        studentRepo.add(new Student(10L, "Nastia", "Kosh", 20, 89.5, g1));
        studentRepo.add(new Student(11L, "Oleg", "Koshovyi", 22, 92.0, g1));
        studentRepo.add(new Student(12L, "Anna", "Ivanenko", 19, 75.0, g2));
        studentRepo.add(new Student(13L, "Bohdan", "Petrenko", 21, 92.0, g2));
        studentRepo.add(new Student(14L, "Ira", "Shevchenko", 23, 81.0, g3));
        studentRepo.add(new Student(15L, "Ivan", "Shevchenko", 20, 95.0, g3));


        LOGGER.info("Students with last name 'Shevchenko':");
        studentRepo.findByLastName("Shevchenko")
                .forEach(s -> LOGGER.info("  " + s));

        LOGGER.info("Students with name containing 'an':");
        studentRepo.findByNameContains("an")
                .forEach(s -> LOGGER.info("  " + s));

        LOGGER.info("Students with age between 20 and 22:");
        studentRepo.findByAgeRange(20, 22)
                .forEach(s -> LOGGER.info("  " + s));

        LOGGER.info("Students from group CS-102:");
        studentRepo.findByGroupName("CS-102")
                .forEach(s -> LOGGER.info("  " + s));

        LOGGER.info("Top 3 students by grade:");
        studentRepo.findTopByGrade(3)
                .forEach(s -> LOGGER.info("  " + s));

        double avgGrade = studentRepo.calculateAverageGrade();
        LOGGER.info("Average grade of all students: " + avgGrade);

        long countAbove90 = studentRepo.countWithGradeAbove(90.0);
        LOGGER.info("Number of students with grade > 90: " + countAbove90);

        LOGGER.info("Groups with name containing 'CS-1':");
        groupRepo.findByNameContains("CS-1")
                .forEach(g -> LOGGER.info("  " + g));

        LOGGER.info("Groups with id between 1 and 2:");
        groupRepo.findByIdRange(1L, 2L)
                .forEach(g -> LOGGER.info("  " + g));

        LOGGER.info("All group names (map + collect):");
        List<String> names = groupRepo.getAllGroupNames();
        names.forEach(n -> LOGGER.info("  " + n));

        compareStreamPerformance();

        LOGGER.info("=== Lab 6 Demo finished ===");
    }

    private static void compareStreamPerformance() {
        LOGGER.info("Comparing stream vs parallelStream performance...");

        List<Integer> numbers = IntStream.rangeClosed(1, 2_000_000)
                .boxed()
                .collect(Collectors.toCollection(ArrayList::new));

        long startSeq = System.nanoTime();
        long sumSeq = numbers.stream()
                .mapToLong(i -> i * 2L)
                .reduce(0L, Long::sum);
        long timeSeq = System.nanoTime() - startSeq;
        LOGGER.info("Sequential stream sum=" + sumSeq + ", time=" + (timeSeq / 1_000_000) + " ms");

        long startPar = System.nanoTime();
        long sumPar = numbers.parallelStream()
                .mapToLong(i -> i * 2L)
                .reduce(0L, Long::sum);
        long timePar = System.nanoTime() - startPar;
        LOGGER.info("Parallel stream sum=" + sumPar + ", time=" + (timePar / 1_000_000) + " ms");
    }
}
