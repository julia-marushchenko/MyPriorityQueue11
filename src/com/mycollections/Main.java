/**
 * Java program to use toArray() method for Queue.
 */

package com.mycollections;

import java.util.*;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating a queue of Student
        Queue<Float> myQueue = new PriorityQueue<>();

        // Adding elements to myQueue
        myQueue.add(3.0F);
        myQueue.add(9.1F);
        myQueue.add(21.0F);
        myQueue.add(0.9F);
        myQueue.add(9.3F);
        myQueue.add(10.3F);
        myQueue.add(11.9F);
        myQueue.add(12.0F);
        myQueue.add(17.9F);
        myQueue.add(18.3F);

        // Printing the myQueue to console.
        System.out.println(myQueue);

        // Using toArray() method
        Object arr [] = myQueue.toArray();

        // Printing the array to console
        for (int index = 0; index < arr.length; index++) {

            System.out.println(arr[index]);

        }
    }
}