public class Nestedwhile {
    public static void main(String[] args) {
        int i = 0;
        while (i <= 5) {
            int j = 0;
            while (j <= 5) {
                System.out.println("i: " + i + " j: " + j);
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
