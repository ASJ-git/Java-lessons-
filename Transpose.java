public class Transpose {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int[][] transposedArrary = new int[arr[0].length][arr.length];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                transposedArrary[j][i] = arr[i][j];

            }
        }
        for (int i = 0; i < transposedArrary.length; i++) {
            for (int j = 0; j < transposedArrary[i].length; j++) {
                System.out.print(transposedArrary[i][j] + " ");
            }
            System.out.println();
        }

    }
}
