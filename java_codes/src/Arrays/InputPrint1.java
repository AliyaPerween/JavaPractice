package Arrays;
//User input an Array then print.
import java.util.Scanner;
public class InputPrint1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your length of list: ");
        int len = sc.nextInt();
        int [] list = new int[len];
        System.out.println("Enter your element of list:");
        for(int i=0; i<len; i++){
            list[i] = sc.nextInt();
        }
        for(int i=0; i<len; i++){
            System.out.println(list[i]);
        }
    }
}