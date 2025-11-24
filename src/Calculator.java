import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double inputOne = 0;
        double inputTwo = 0;

        System.out.print("Write your first number: ");
        inputOne = scanner.nextDouble();

        System.out.print("Write your second number: ");
        inputTwo = scanner.nextDouble();

        System.out.println("Mutipication of your numbers is: " + (inputOne * inputTwo));
        System.out.println("Subtraction of your numbers is: " + (inputOne - inputTwo));
        System.out.println("Addition of your numbers is: " + (inputOne + inputTwo));
        System.out.println("Division of your numbers is: " + (inputOne / inputTwo));
    }
}
