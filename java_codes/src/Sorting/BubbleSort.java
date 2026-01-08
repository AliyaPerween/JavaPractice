package Sorting;
//user input an array, Sort that array using Bubble sort.
import java.util.Scanner;
public class BubbleSort {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        int size = sc.nextInt();
        int []arr = new int[size];
        System.out.println("Input elements of array:");
        for(int i =0; i <size; i++){
            arr[i] = sc.nextInt();
        }
        for(int k =0; k <size-1; k++){
            for(int j=0; j < size-k-1; j++){
                if(arr[j] > arr[j+1]){
                    //swap
                    int var = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = var;
                }
            }
        }
        System.out.println("Output Sorted array:");
        for(int i=0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
    }
}