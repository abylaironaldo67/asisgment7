import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[] a = new String[n];

        int count = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.next();

            if (a[i].startsWith("A")) {
                count++;
            }
        }

        System.out.println(count);
    }
}