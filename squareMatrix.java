public class SquareMatrix {
    public static void main(String[] args) {
        int[] squareMatrix[] = new int[3][3];

        for (int i = 0; i < squareMatrix.length; i++) {
            for (int j = 0; j < squareMatrix[i].length; j++) {
                squareMatrix[i][j] = (i + 1) * (j + 1);
                System.out.print(squareMatrix[i][j] + " ");
            }
            
            System.out.println();
        }
    }
}
