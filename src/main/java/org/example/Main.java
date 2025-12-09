package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your current age");
        int age = input.nextInt();
        int ageLeft = 100-age;
        System.out.println("years you have until they are 100 : "+ageLeft);

    }
}