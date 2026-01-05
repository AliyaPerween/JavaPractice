package NextPractice;
//Sum of All Digit 41579. Output 4+1+5+7+9= 26

public class SumAllDigit {
    public static void main(String[] args) {
        int a = 94157;
        int sum = 0;
        while(a > 0){
            int digit = a % 10;
            sum = sum + digit;
            a = a/10;
        }
        System.out.println("Sum of All Digit (41579) : " +sum);
    }
}