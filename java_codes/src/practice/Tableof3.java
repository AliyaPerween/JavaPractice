package practice;//Write a table of 3 using for Loop.

public class Tableof3{
    public static void main(String[] args) {
        int n=3;
        System.out.println("Table of 3");

        for(int i=1; i<=10;i++){
            System.out.println(n+" * "+i+" = " +n * i);
        }
    }
}