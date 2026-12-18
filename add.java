import java.util.Scanner;

public class Add {
    // new commit on 18/12
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int firstNumber = input.nextInt();
        System.out.println("Enter the second number: ");
        int secondNumber = input.nextInt();


        int sum = firstNumber + secondNumber;
        System.out.println("The sum is " + sum);

        input.close();
    }
}
