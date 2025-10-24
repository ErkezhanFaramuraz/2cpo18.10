import java.util.*;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String name) {
        super("Студент " + name + " не найден!");
    }
}

class LowGradeException extends Exception {
    public LowGradeException(String name, int grade) {
        super("У студента " + name + " низкая оценка: " + grade);
    }
}

public class Main {

    public static void findGrade(Map<String, Integer> grades, String student)
            throws StudentNotFoundException, LowGradeException {

        if (!grades.containsKey(student)) {
            throw new StudentNotFoundException(student);
        }

        int grade = grades.get(student);

        if (grade < 50) {
            throw new LowGradeException(student, grade);
        }

        System.out.println(student + " имеет удовлетворительную оценку: " + grade);
    }

    public static void main(String[] args) {
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Алия", 85);
        grades.put("Еркежан", 45);
        grades.put("Айдар", 60);

        try {
            findGrade(grades, "Алия");
            findGrade(grades, "Еркежан");
            findGrade(grades, "Бекзат");
        }
        catch (LowGradeException e) {
            System.out.println("⚠️ Низкая оценка: " + e.getMessage());
        }
        catch (StudentNotFoundException e) {
            System.out.println("❌ Ошибка: " + e.getMessage());
        }
    }
}