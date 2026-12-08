public class Pgm {
    public static void main(String[] args) {
        greet();
    }

    static void greet() {
        System.out.println("Good Morning.....");
    }
}

class Pgm1 {
    public static void main(String[] args) {
        add(10, 20);
    }

    static void add(int a, int b) {
        int c = a + b;
        System.out.println(c);
    }
}

class Pgm2 {
    public static void main(String[] args) {
        int res = add();
        System.out.println(res);
    }

    static int add() {
        int a = 20;
        int b = 30;
        int res = a + b;
        return res;
    }
}

class Pgm3 {
    public static void main(String[] args) {
        int a = 10;
        int b = 8;
        int res = add(a, b);
        System.out.println(res);
    }

    static int add(int a, int b) {
        int res = a + b;
        return res;
    }
}