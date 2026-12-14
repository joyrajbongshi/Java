package com.joyrajbongshi.collection.Queue;

import java.util.*;

public class Main{

    public static void main(String[] args) {

        Queue<Integer> pq = new PriorityQueue<>();

        pq.add(50);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(30);
        System.out.println("Head: " + pq.peek());

        // Retrieve elements in priority order
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }

        System.out.println();

    }
}
