public class breakloop {
    public static void main(String[] args) {
        int i = 1;
        outer: while (i <= 5) {
            int j = 1;
            inner: while (j <= 5) {
                if (i == 3) {
                    break outer;
                }
                System.out.println("i: " + i + " j: " + j);
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
