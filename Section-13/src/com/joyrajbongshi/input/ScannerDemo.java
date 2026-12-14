package com.joyrajbongshi.input;

import java.util.Scanner;

public class ScannerDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the your name: ");
        String name = sc.nextLine();

        System.out.print("Enter the Your age: ");
        int age = sc.nextInt();

        System.out.println("Name : " + name + " -- Age : " + age);

        System.out.println();

        sc.close();
    }

}
