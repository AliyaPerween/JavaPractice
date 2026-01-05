package NextPractice;
//Sum Of First 'n' natural number using "For" loop
import java.util.Scanner;

public class SumNaturalNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num ;
        System.out.println("Enter your n Number:");
        num = sc.nextInt();
        int sum =0;
        for(int i = 1; i<= num; i++ ){
           sum = sum + i; //sum += i
        }
        System.out.println("Sum of "+num+" Natural Number : " +sum );
    }
}
