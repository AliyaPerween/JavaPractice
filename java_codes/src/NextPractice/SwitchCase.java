package NextPractice;//Input from console an alphabet.Output as vowel/Consonant
import java.util.Scanner;
public class SwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you letter : ");
        char alpha = sc.next().toLowerCase().charAt(0);
        switch(alpha){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vowel");
                break;
            default:
                System.out.println("Consonant");
        }
    }
}
