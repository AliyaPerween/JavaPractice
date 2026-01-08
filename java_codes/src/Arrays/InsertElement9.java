package Arrays;
//Insert an element at a given index.
import java.util.Scanner;
public class InsertElement9 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int [] orgArray = {7,9,7,0,3,1,0,1,6};
        System.out.println("On which index insert an element?");
        int idx = sc.nextInt();
        System.out.println("Input element number:");
        int num = sc.nextInt();
        //Create new array
        int [] arr = new int[orgArray.length+1];
        for(int i=0; i<orgArray.length; i++){
            arr[i] = orgArray[i];
        }
        for(int k = arr.length-1; k > idx; k--){
            arr[k] = arr[k-1];
        }
        arr[idx] = num ;
        System.out.println("Output: (New Array after insert a new element at index "+idx+")");
        for(int i=0; i<=arr.length-1; i++){
            System.out.print(arr[i] + " ");
        }
    }
}