package Recursion;
//Print Fibonacci Series.
import java.util.Scanner;
public class PrintFiv5 {
    public static void fivPrint(int a, int b, int n) {
        if(n==0){
            return;
        }
        int c = a+b;
        System.out.println(c);
        fivPrint(b,c,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input nth term");
        int n = sc.nextInt();
        int a =0;
        int b =1;
        System.out.println(a);
        System.out.println(b);
        fivPrint(a,b,n-2);
    }
}
