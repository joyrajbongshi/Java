package com.joyrajbongshi.log;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingDemo {

    private static Logger logger = Logger.getLogger(LoggingDemo.class.getName());

    public static void main(String[] args) {

        logger.info("This is info level logging");
        logger.log(Level.INFO, "This is info level logging");
        System.out.println("This is info level logging");
    }

//    public static Logger getLogger() {
//        return logger;
//    }
//
//    public static void setLogger(Logger logger) {
//        LoggingDemo.logger = logger;
//    }
}
