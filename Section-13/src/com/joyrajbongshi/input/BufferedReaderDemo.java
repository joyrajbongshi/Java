package com.joyrajbongshi.input;

import java.io.*;


public class BufferedReaderDemo {

    public static void main(String[] args) throws IOException {

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(isr);

        System.out.println("Please enter a value: ");
        String input = bf.readLine();
        System.out.println("The use entered a value: " + input);

        bf.close();

    }


}
