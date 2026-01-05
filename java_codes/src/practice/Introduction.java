package practice;

import java.util.Scanner;

public class Introduction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What is your Name? ");
        String Name = sc.nextLine();

        System.out.println("How old are you? ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.println("Which City are you from? ");
        String city = sc.nextLine();

        System.out.println("My practice.Introduction:");
        System.out.println("Hello, my name is " + Name +".\nI am "+ age + " years old and and i live in " +city + ".");
    }
}
