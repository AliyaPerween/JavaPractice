package Arrays;
//Count positive, negative and zero elements
public class NegativePositive7 {
    public static void main(String[] args) {
        int [] arr = {5,2,-1,-4,0,7,-6,0,3};
        int Pcount = 0 ;
        int Ncount = 0 ;
        int zero= 0;
        for(int i=0; i<=arr.length-1; i++){
            if(arr[i] > 0) {
                Pcount++ ;
            }
            else if(arr[i] < 0) {
                Ncount++ ;
            }
            else{
                zero++ ;
            }
        }
        System.out.println("Positive element count: " +Pcount);
        System.out.println("Negative element count: " +Ncount);
        System.out.println("zero element count: " +zero);
    }
}