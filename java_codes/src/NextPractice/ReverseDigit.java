package NextPractice;
//Print Reverse the Number 41975
public class ReverseDigit {
    public static void main(String[] args) {
        int num = 41975;
        int reverse = 0;

        while( num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        System.out.println("Reverse of 41975 : " +reverse);
    }
}