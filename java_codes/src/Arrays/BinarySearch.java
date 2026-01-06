package Arrays;
//user input a number (n), Print n is Found or Not in an array using Binary search.
import java.util.Scanner;
public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {1,2,3,5,6,7,8,10,12};
        System.out.print("Input searching number: ");
        int n = sc.nextInt();
        int st = 0;
        int end = arr.length-1;
        int mid = st + end /2 ;
        while(st <= end){
            if(arr[mid] == n){
                System.out.println("Found");
                return;
            }
            else if(arr[mid] < n){
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
            mid = st + (end -st)/2 ;
        }
        System.out.println("NOT Found");
    }
}