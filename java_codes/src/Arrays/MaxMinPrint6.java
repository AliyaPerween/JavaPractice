package Arrays;
//Find the maximum & minimum element.
public class MaxMinPrint6 {
    public static void main(String[] args) {
        int [] arr = {3,8,4,2,2,1,5};
        //maximum element
        int max =Integer.MIN_VALUE;
        System.out.println(max);
//        int max = arr[0];
        for(int i=0; i<arr.length; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println("Maximum element is: "+max);
        //minimum element
        int min = Integer.MAX_VALUE;
        System.out.println(min);
        for(int j=0; j<arr.length; j++){
            if(min > arr[j]){
                min = arr[j];
            }
        }
        System.out.println("Minimum element is: "+min);
    }
}