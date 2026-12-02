import java.util.*;

public class UserInput {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the Sentence: ");
        String i = s.nextLine();
        System.out.println("Sentence: " + i);
        System.out.println();

        System.out.println("Enter the Byte value: ");
        byte a = s.nextByte();
        System.out.println("Byte value: " + a);
        System.out.println();

        System.out.println("Enter the Short value: ");
        Short b = s.nextShort();
        System.out.println("Short value: " + b);
        System.out.println();

        System.out.println("Enter the Long value: ");
        Long c = s.nextLong();
        System.out.println("Long value: " + c);
        System.out.println();

        System.out.println("Enter the Integer value: ");
        int d = s.nextInt();
        System.out.println("Integer value: " + d);
        System.out.println();

        System.out.println("Enter the Float value: ");
        Float e = s.nextFloat();
        System.out.println("Float value: " + e);
        System.out.println();

        System.out.println("Enter the Double value: ");
        double f = s.nextDouble();
        System.out.println("Double value: " + f);
        System.out.println();

        System.out.println("Enter the Boolean value: ");
        boolean g = s.nextBoolean();
        System.out.println("Boolean value: " + g);
        System.out.println();

        System.out.println("Enter the String value: ");
        String h = s.next();
        System.out.println("String value: " + h);
        System.out.println();

    }
}
