public class Fibonacci {

    public static void main(String[] args) {
        int a = 0;
        int b = 1;

        int n = 10;
        for (int i = 0; i < n; i++) {
            System.out.println(a + "");

            // [a, b] = [b, a+b]

            int temp = b;
            b = a + b;
            a = temp;
        }
    }
}