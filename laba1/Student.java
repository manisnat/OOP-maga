public class Student {
    String name;
    int age;
    double averageRating;
    boolean isBudget;

    public Student(String name, int age, double averageRating, boolean isBudget) {
        this.name = name;
        this.age = age;
        this.averageRating = averageRating;
        this.isBudget = isBudget;
    }

    void print() {
        System.out.printf("%20s %3d %4.2f %5b\n", name, age, averageRating, isBudget);
    }

    void printToFile(java.io.PrintStream stream) {
        stream.printf("%20s %3d %4.2f %5b\n", name, age, averageRating, isBudget);
    }
}
