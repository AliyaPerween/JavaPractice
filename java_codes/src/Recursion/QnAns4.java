package Recursion;
//Reverse a String using recursion.
import java.util.Scanner;
public class QnAns4 {
    public static String wordRev(String word){
        if(word.length()==0) {
            return "";
        }
        String subStr = wordRev(word.substring(0, word.length()-1));
        String RevStr = word.charAt(word.length()-1) + subStr;
        return RevStr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word");
        String word = sc.nextLine();
        System.out.println(wordRev(word));
    }
}