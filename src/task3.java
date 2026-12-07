import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] a = new int[n + m];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = n; i < n + m; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n + m; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
