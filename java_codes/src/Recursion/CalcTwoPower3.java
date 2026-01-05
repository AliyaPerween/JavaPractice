package Recursion;
//X^A * Y^B
import java.util.Scanner;
public class CalcTwoPower3 {
    public static int power(int num, int pow) {
        if (pow == 0) {
            return 1;
        }
        int powm1 = power(num, pow - 1);
        int solve = num * powm1;
        return solve;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X: ");
        int x = sc.nextInt();
        System.out.print("Enter exponent A: ");
        int a = sc.nextInt();
        System.out.print("Enter Y: ");
        int y = sc.nextInt();
        System.out.print("Enter exponent B: ");
        int b = sc.nextInt();
        int result = power(x, a) * power(y, b);
        System.out.println("Result = " + result);
    }
}