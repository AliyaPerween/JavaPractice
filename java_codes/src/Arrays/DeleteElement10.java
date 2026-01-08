package Arrays;
//Delete an element from array
import java.util.Scanner;
public class DeleteElement10 {
    static void main() {
        Scanner sc = new Scanner(System.in);
//        int [] array = {7,9,7,0,3,1,0,1,6};
        System.out.println("Input length of array:");
        int len = sc.nextInt();
        int [] array = new int[len];
        System.out.println("Enter element of array:");
        for(int i=0; i<len; i++){
            array[i] = sc.nextInt();
        }
        System.out.println("On which index Delete an element?");
        int idx = sc.nextInt();
        for(int j = idx; j <= array.length-2; j++){
            array[j] = array[j+1];
        }
        System.out.println("Output: (Array after delete an element at index "+idx+")");
        for(int i=0; i<=array.length-1 ; i++){
            System.out.print(array[i] + " ");
        }
    }
}
