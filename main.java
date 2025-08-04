import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for input
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        long factorial = 1;

        if (num < 0) {
            System.out.println("Factorial does not exist for negative numbers.");
        } else {
            for (int i = 1; i <= num; i++) {
                factorial *= i;
            }
            System.out.println("The factorial of " + num + " is " + factorial + ".");
        }

        scanner.close();
    }
}

