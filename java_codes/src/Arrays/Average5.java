package Arrays;
//Find the average of array elements
import java.util.Scanner;
public class Average5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int size = sc.nextInt();
        int [] arr = new int[size];
        int sum =0;
        for(int i=0; i<size; i++){
            System.out.println("Enter your "+(i+1)+" element of array");
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        int average = sum/size;
        System.out.println("Average is: "+average);
    }
}