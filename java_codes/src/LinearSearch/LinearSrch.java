package LinearSearch;
//user input an array and searching number then Print searching number Found or NOT Found in that array.
import java.util.Scanner;
public class LinearSrch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int size = sc.nextInt();
        int [] list = new int[size];
        for(int i=0; i<size; i++) {
            System.out.println("Enter your " + (i+1) + " element of array");
            list[i] = sc.nextInt();
        }
        System.out.print("Input Searching number: ");
        int f = sc.nextInt();
        for(int i =0; i <size; i++){
            if(list[i] == f){
                System.out.println("Searching number found.");
                return;
            }
        }
        System.out.println("Searching number NOT found.");
    }
}