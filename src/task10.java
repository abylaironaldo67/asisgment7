import java.util.Scanner;
import java.util.Arrays;

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[] a = new String[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }

        Arrays.sort(a);

        for (int i = 0; i < n; i++) {
            if (a[i].length() >= 4) {
                System.out.print(a[i] + " ");
            }
        }
    }
}
