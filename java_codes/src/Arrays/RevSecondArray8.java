package Arrays;
//Copy elements from one array to another and print the second array in reverse order.
public class RevSecondArray8 {
    public static void main(String[] args) {
        int [] arr = {2,7,4,3,2,5};
        int [] newArr = new int[arr.length] ;
        for(int i=0; i<arr.length; i++){
            newArr[i] = arr[i];
        }
        System.out.println("Reverse of new array:");
        for(int i = newArr.length-1; i>=0; i--){
            System.out.print(newArr[i] + " ");
        }
    }
}