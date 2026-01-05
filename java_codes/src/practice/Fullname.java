package practice;
import java.util.Scanner;

public class Fullname {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine();

        String FullName = firstName + " " + lastName;

        System.out.println("your fullname is: "+FullName);
    }
}
