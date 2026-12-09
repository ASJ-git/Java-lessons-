public class FunctionSet {
    public static void main(String[] args) {
        double x = 0.0;
        double value = 0.0;

        for (double i = 0; i <= 10; i += 0.5) {
            x = i;

            if (x > 5) {
                value = Math.pow(x, 3) + (5 * x);
                System.out.println(value);

            } else if (x == 5) { 
                
                value = Math.pow(x, 4) - (5 * x);
                System.out.println(value);

            } else {
                value = -Math.pow(x, 3) - (5 * x);
                System.out.println(value);

            }
        }
    }

}
