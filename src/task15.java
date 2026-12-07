import java.util.Scanner;

public class task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] a = new long[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }

        long min = Long.MAX_VALUE;
        int x = 0, y = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long d = Math.abs(a[i] - a[j]);

                if (d < min) {
                    min = d;
                    x = i + 1;
                    y = j + 1;
                }
            }
        }

        System.out.println(min);
        System.out.println(x + " " + y);
    }
}
