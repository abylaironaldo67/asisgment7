import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] a = new int[100];
        int n = 0;

        while (true) {
            int x = sc.nextInt();

            if (x == 0) {
                break;
            }

            if (x > 0) {
                a[n] = x;
                n++;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
    }
}
