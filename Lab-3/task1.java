import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = input.nextInt();

        System.out.print("Enter ending number: ");
        int end = input.nextInt();

        int count = 0;

        // Count even numbers
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                count++;
            }
        }

        int[] evenNumbers = new int[count];
        int index = 0;

        // Store even numbers in array
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                evenNumbers[index] = i;
                index++;
            }
        }

        // Display even numbers
        System.out.println("Even numbers in the range:");
        for (int i = 0; i < evenNumbers.length; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
    }
}