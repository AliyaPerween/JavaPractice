package Arrays;
//user input an array.Reverse print that array using recursion/loop.
import java.util.Scanner;
public class ReversePrint3 {
    public static void reverseArray(int []arr, int n){
        if(n < 0){
            return;
        }
        System.out.println(arr[n]);
        reverseArray(arr,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your length of Array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        for(int i=0; i<n; i++){
            System.out.println("Enter your "+(i+1)+" element of array");
            arr[i] = sc.nextInt();
        }
        reverseArray(arr,n-1);

//        System.out.println("output is:");
//        for(int j=n-1; j>=0; j--){
//            System.out.println(arr[j]);
//        }
    }
}