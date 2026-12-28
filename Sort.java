public class Sort {
    public static void main(String[] args) {
        int numbers[] = { 4, 2, 5, 1, 7 };

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i; j < i; j++) {
                if (numbers[i] > numbers[i + 1]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = temp;
                }
            }
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
