package practice;
import java.util.Scanner;

public class Sum3Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your first Number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter your Second Number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter your Third Number: ");
        int num3 = sc.nextInt();

        int Sum = num1 + num2 + num3;
        System.out.println("Sum is: " +Sum);
    }
}
