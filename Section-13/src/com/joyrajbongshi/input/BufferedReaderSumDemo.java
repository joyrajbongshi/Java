package com.joyrajbongshi.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderSumDemo {

    public static void main(String[] args) throws IOException {

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(isr);

        System.out.println("Please enter a first numeric value: ");
        String input1 = bf.readLine();

        System.out.println("Please enter a second numeric value: ");
        String input2 = bf.readLine();

        int num1 = Integer.parseInt(input1);
        int num2 = Integer.parseInt(input2);

        System.out.println("Now summation of two numbers :  " + (num1 + num2));

    }
}
