public class addMatrix {
    public static void main(String[] args) {
        int[][] matrixA = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int[][] matrixB = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int[][] matrixSum = new int[matrixA.length][matrixA[0].length];

        if (matrixA.length == matrixB.length && matrixA[0].length == matrixB[0].length) {

            for (int i = 0; i < matrixA.length; i++) {
                for (int j = 0; j < matrixA[0].length; j++) {
                    matrixSum[i][j] = matrixA[i][j] + matrixB[i][j];

                    System.out.print(matrixSum[i][j] + " ");
                }
                System.out.println();
            }

        } else {
            System.out.println("Matrices are not compatible");
        }
    }

}
