package Recursion;
//Print nth number of Fibonacci Series.
import java.util.Scanner;
public class Fibonacci6 {
    public static int fibSum(int num){
         if(num==0)
            return 0;
        if(num==1)
            return 1;
        return fibSum(num-2)+fibSum(num-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input nth number");
        int num = sc.nextInt();
        System.out.println(fibSum(num));
    }
}