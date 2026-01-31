package SetsTest;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Student {

    String id;
    List<Integer> grades;

    public Student(String id, List<Integer> grades) {
        this.id = id;
        this.grades = grades;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", grades=" + grades +
                '}';
    }
}

class Faculty{

    Map<String, Student> mapa;

    public Faculty(){
        mapa = new HashMap<>();
    }

    public void addStudent(String id, List<Integer> grades) throws Exception{
        if (mapa.get(id) == null){
            mapa.put(id, new Student(id, grades));
        }
        else{
            throw new Exception("Student with ID " + id + " already exists");
        }
    }

    public void addGrade(String id, int grade){
        mapa.get(id).grades.add(grade);
    }

    public Set<Student> getStudentsSortedByAverageGrade(){
        return mapa.values().stream()
                .sorted(Comparator.comparing(
                        (Student s) -> s.grades.stream().mapToInt(Integer::intValue).average().orElse(0)).reversed()
                ).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public Set<Student> getStudentsSortedByCoursesPassed(){
        return mapa.values().stream()
                .sorted(Comparator.comparing(
                        (Student s) -> s.grades.size()).reversed()
                        .thenComparing(Comparator.comparing( (Student s) -> s.grades.stream().mapToInt(Integer::intValue).average().orElse(0)).reversed())

                ).collect(Collectors.toCollection(LinkedHashSet::new));
    }

}


public class SetsTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Faculty faculty = new Faculty();

        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String[] tokens = input.split("\\s+");
            String command = tokens[0];

            switch (command) {
                case "addStudent":
                    String id = tokens[1];
                    List<Integer> grades = new ArrayList<>();
                    for (int i = 2; i < tokens.length; i++) {
                        grades.add(Integer.parseInt(tokens[i]));
                    }
                    try {
                        faculty.addStudent(id, grades);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "addGrade":
                    String studentId = tokens[1];
                    int grade = Integer.parseInt(tokens[2]);
                    faculty.addGrade(studentId, grade);
                    break;

                case "getStudentsSortedByAverageGrade":
                    System.out.println("Sorting students by average grade");
                    Set<Student> sortedByAverage = faculty.getStudentsSortedByAverageGrade();
                    for (Student student : sortedByAverage) {
                        System.out.println(student);
                    }
                    break;

                case "getStudentsSortedByCoursesPassed":
                    System.out.println("Sorting students by courses passed");
                    Set<Student> sortedByCourses = faculty.getStudentsSortedByCoursesPassed();
                    for (Student student : sortedByCourses) {
                        System.out.println(student);
                    }
                    break;

                default:
                    break;
            }
        }

        scanner.close();
    }
}
