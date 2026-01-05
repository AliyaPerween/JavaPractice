package Recursion;
//find sum of n natural number using recursion.
import java.util.Scanner;
public class SumNum1 {
    public static void PrintSum(int n, int sum){
        if(n==1){
            sum += n;
            System.out.print("Sum of n natural number:" +sum);
            return;
        }
        sum = sum +n;
        PrintSum(n-1,sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your n number");
        int n = sc.nextInt();
        int sum = 0;
        PrintSum(n,sum);
    }
}
