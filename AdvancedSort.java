public class AdvancedSort {

    public static void main(String[] args) {
        int numbers[] = { 4, 2, 5, 1, 7 };

        boolean sorted = true;

        while (sorted) {
            sorted = false;
            for (int j = 0; j < numbers.length - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                    sorted = true;
                }
            }
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
}