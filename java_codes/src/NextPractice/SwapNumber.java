package NextPractice;//Swap 2 number without using third variable.
import java.util.Scanner;
public class SwapNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        System.out.print("Enter First Number : ");
        a = sc.nextInt();
        System.out.print("Enter Second Number : ");
        b = sc.nextInt();
        System.out.println("Number Swaping =>");
        //let a = 10; b = 4;
        a = a+b; //10 + 4 = 14
        b = a-b; //14 - 4 = 10
        a = a-b; //14 - 10 = 4
        System.out.println("First Number : " +a );
        System.out.println("Second Number : " +b );
    }
}