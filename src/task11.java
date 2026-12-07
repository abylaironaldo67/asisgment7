import java.util.Scanner;
import java.util.Arrays;

public class task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[100000];

        int n = 0;

        while (sc.hasNextInt()) {
            a[n] = sc.nextInt();
            n++;
        }

        Arrays.sort(a, 0, n);

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
