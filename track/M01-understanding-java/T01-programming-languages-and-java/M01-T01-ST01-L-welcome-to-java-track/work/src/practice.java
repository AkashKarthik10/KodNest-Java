public class practice {
    public static void main(String[] args) {
        int[] arr = { 1, 45, 8, 9, 7 };
        int lar = arr[0];
        int sec = arr[0];
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (arr[i] > lar) {
                sec = lar;
                lar = arr[i];
            } else if (sec < arr[i] && arr[i] != lar) {
                sec = arr[i];
            }
            System.out.println(sec);
        }
        System.out.println(sec);
    }

}
