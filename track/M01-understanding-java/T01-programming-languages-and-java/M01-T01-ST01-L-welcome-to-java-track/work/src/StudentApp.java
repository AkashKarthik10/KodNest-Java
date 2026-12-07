public class StudentApp {
    public static void main(String[] args) {
        Student Koushik = new Student();
        Koushik.age = 23;
        Koushik.height = 6.1;
        System.out.println("Koushik age = " + Koushik.age);
        System.out.println("Koushik height = " + Koushik.height);
        Koushik.run();
    }
}

class Student {
    int age;
    double height;

    void run() {
        System.out.println("Studying");
    }
}