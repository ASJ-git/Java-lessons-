public class Trace {
    public static void main(String[] args) {
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        double trace = 0.0;
        double productOfDiagonals = 1;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i == j) {
                    trace += matrix[i][j];
                    productOfDiagonals *= matrix[i][j];
                }
            }
        }
        System.out.println(trace);
        // for a diagonal and triangular matrix its determinant is its productOfDiagonal
        System.out.println(productOfDiagonals);
    }
}
