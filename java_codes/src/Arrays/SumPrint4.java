package Arrays;
//Find the sum of all elements in an array.

public class SumPrint4 {
    public static void main(String[] args) {
        int [] arr = {3,8,4,2,2,1,5};
        int sum = 0;
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        System.out.println("Total sum of element is: "+sum);
    }
}