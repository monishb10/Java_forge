import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int product = 1;

        n = Math.abs(n);

        if (n == 0) {
            product = 0;
        }

        for (; n != 0; n = n / 10) {
            product *= n % 10;
        }

        System.out.print(product);
    }
}