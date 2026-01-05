package Recursion;
//Find power of a number. (n^P) using recursion.
import java.util.Scanner;
public class CalcPower2 {
    public static int calc_power(int num, int power) {
        if (power == 0) {
            return 1;
        }
            int nPowpm1 = calc_power(num, power - 1);
            int npowp = num * nPowpm1;
            return npowp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input Number: " );
        int num = sc.nextInt();
        System.out.print("Input exponent number: ");
        int power = sc.nextInt();
        System.out.println(calc_power(num,power));
//          int result = 0;
//          for(int i=1 ; i<=power ; i++){
//          result = result * num;
//          }
//          System.out.println("Result is: " +result);
    }
}
//n^P= n*n^p-1
//Find power of a number. (n^P)
//          int power = 1;
//          for (int i = 1; i <= n; i++) {
//          power = power * digit;