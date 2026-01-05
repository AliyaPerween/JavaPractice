package Palindrome;
//Palindrome String.
import java.util.Scanner;
public class Words {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word:");
        String word = sc.nextLine();
        int front = 0;
        int back = word.length()-1;
        while(front<=back &&
                word.charAt(front)== word.charAt(back)){
            front++;
            back--;
        }
        if(front>back){
            System.out.println("your word is Palindrome.");
        }else{
            System.out.println("your word is NOT Palindrome.");
        }
    }
}