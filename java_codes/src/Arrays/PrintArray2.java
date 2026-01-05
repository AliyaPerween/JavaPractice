package Arrays;
//input an array from console.print that array using recursion.
import java.util.Scanner;
public class PrintArray2 {
    public static void printArray(int []arr, int idx){
        if(idx == arr.length){
            return;
        }
        System.out.println(arr[idx]);
        printArray(arr, idx+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your length of Array:");
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0; i <=n-1; i++){
            System.out.println("Enter your "+i+" element of array");
            arr[i] = sc.nextInt();
        }
        printArray(arr,0);
    }
}