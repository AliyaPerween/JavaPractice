package LinearSearch;
//Find the last occurrence of a number in the array. Give the index of last occurrence.
import java.util.Scanner;
public class LastOccur {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int []arr = {3,2,-5,2,6,8,7,2,3,-5,9,7,6,8};
        System.out.println("Input which number find last occurrence?");
        int occurLast = sc.nextInt();
        for(int i = arr.length -1; i >= 0; i--){
            if(arr[i] == occurLast){
                System.out.println("index of last occurrence: "+i);
                break;
            }
        }
        System.out.println("Element NOT found (Invalid Input).");
    }
}