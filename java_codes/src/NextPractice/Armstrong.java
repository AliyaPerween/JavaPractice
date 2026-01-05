package NextPractice;
//Input number from console.Print is numbers are armstrong or not?
import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num;
        System.out.print("Enter your number: ");
        num = sc.nextInt();
        int org = num;
        int sum =0;
        while(num>0){
            int digit = num % 10;
            int power = digit* digit *digit;
            sum = sum +power;
            num = num /10;
        }if(sum == org)
            System.out.println("This number is an Armstrong Number.");
        else
            System.out.println("This number is NOT an Armstrong Number.");
    }
}