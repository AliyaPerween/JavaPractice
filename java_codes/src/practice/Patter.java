package practice;
// Pattern holo rectangle.
public class Patter {
    public static void main(String[] args) {
        int row = 4;
        int column = 5;
        //outer loop
        for(int i = 1; i<= 4; i++){
            //inner loop
            for(int j = 1; j<= 5; j++){
                if(i== 1|| j==1||i==row||j==column)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
