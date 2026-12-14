package com.joyrajbonghi.exception;

import java.util.Scanner;
import java.util.logging.Logger;

public class ArrayIndexOutOfBoundsExceptionDemo {

    private static Logger logger = Logger.getLogger(ArrayIndexOutOfBoundsExceptionDemo.class.getName());

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        Scanner sc = new Scanner(System.in);
        int index = sc.nextInt();
        try {
            System.out.println(arr[index]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            logger.severe("Your given index is out of bounds, try again");
        }
    }


}
