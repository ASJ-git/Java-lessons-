import java.util.Scanner;

public class Fibonacci2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first term: ");
        int a = input.nextInt();
        System.out.print("Enter second term: ");
        int b = input.nextInt();
        System.out.print("Enter the numbeer of terms: ");
        int n = Math.max(input.nextInt(), 3);

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");

            int temp = b;
            b = a + b;
            a = temp;
        }

        input.close();
    }
}
