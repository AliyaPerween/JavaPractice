package LinearSearch;
//user input an array and searching number.Find occurrences of searching number in array.
import java.util.Scanner;
public class LinearSrchCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int size = sc.nextInt();
        int [] list = new int[size];
        System.out.println("Enter element of array:");
        for(int i=0; i<size; i++) {
            list[i] = sc.nextInt();
        }
        System.out.print("Input Searching number: ");
        int f = sc.nextInt();
        int count = 0 ;
        for(int i =0; i <size; i++){
            if(list[i] == f){
                count++ ;
            }
        }
        System.out.println("Occurrences of searching number: " +count);
    }
}