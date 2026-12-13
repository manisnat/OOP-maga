import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[12];

        students[0] = new Student("Анна Смирнова", 19, 4.80, true);
        students[1] = new Student("Борис Иванов", 20, 3.50, false);
        students[2] = new Student("Виктор Петров", 18, 4.10, true);
        students[3] = new Student("Галина Сидорова", 21, 5.00, true);
        students[4] = new Student("Дмитрий Козлов", 22, 3.80, false);
        students[5] = new Student("Елена Волкова", 19, 4.50, true);
        students[6] = new Student("Жанна Морозова", 20, 4.90, false);
        students[7] = new Student("Захар Новиков", 23, 3.20, false);
        students[8] = new Student("Ирина Федорова", 18, 4.70, true);
        students[9] = new Student("Кирилл Соколов", 21, 3.90, true);
        students[10] = new Student("Лариса Павлова", 20, 4.60, false);
        students[11] = new Student("Максим Зайцев", 19, 4.30, true);

        System.out.println("--- Исходный массив ---");
        for (Student s : students) {
            s.print();
        }

        for (int i = 0; i < students.length; i++) {
            int j_max = i;
            for (int j = i + 1; j < students.length; j++) {
                if (students[j_max].averageRating < students[j].averageRating) {
                    j_max = j;
                }
            }
            Student temp = students[i];
            students[i] = students[j_max];
            students[j_max] = temp;
        }

        System.out.println("\n--- Отсортировано по среднему баллу (по убыванию) ---");
        for (Student s : students) {
            s.print();
        }

        for (int i = 0; i < students.length; i++) {
            int j_min = i;
            for (int j = i + 1; j < students.length; j++) {
                if (students[j_min].age > students[j].age) {
                    j_min = j;
                }
            }
            Student temp = students[i];
            students[i] = students[j_min];
            students[j_min] = temp;
        }
        
        System.out.println("\n--- Отсортировано по возрасту (по возрастанию) ---");
        for (Student s : students) {
            s.print();
        }

        try {
            PrintStream out = new PrintStream(new File("students.txt"));
            for (Student s : students) {
                s.printToFile(out);
            }
            out.close();
            System.out.println("\nДанные успешно записаны в файл students.txt");
        } catch (FileNotFoundException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }
}