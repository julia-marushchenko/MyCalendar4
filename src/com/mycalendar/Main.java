/**
 *  Java program to demonstrate abstract class Calendar.
 */

package com.mycalendar;

import java.util.Calendar;

/**
 *  Main class.
 */
public class Main {

      // Entry point for JVM.
    public static void main(String[] args) {

        // Creating an object of Calendar.
        Calendar calendar = Calendar.getInstance();

        // Using get method of Calendar.
        System.out.println("Current day is: " + calendar.get(Calendar.DATE));
        System.out.println("Current month is: " + calendar.get(Calendar.MONTH));
        System.out.println("Current minute is: " + calendar.get(Calendar.MINUTE));
        System.out.println("Current second is: " + calendar.get(Calendar.SECOND));

    }
}