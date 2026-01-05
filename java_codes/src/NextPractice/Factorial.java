package NextPractice;
//Find NextPractice.Factorial of 'n'
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of factorial : ");
        int n = sc.nextInt();
        long fact =1;
        for(int i = 1; i<= n; i++){
            fact = fact * i; //factorial *= i
        }
        System.out.println("Factorial of " +n+ " = " +fact );
    }
}