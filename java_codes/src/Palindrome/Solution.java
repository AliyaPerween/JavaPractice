package Palindrome;
//palindrome Integer.
import java.util.Scanner;
public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        int org =num;
        int reverse = 0;
        while(num>0) {
            int rem = num % 10;
            reverse = reverse * 10 + rem;
            num = num / 10;
        }
        if (org == reverse) {
            System.out.println("This number is Palindrome.");
        } else {
            System.out.println("This number is NOT a Palindrome.");
        }
    }
}