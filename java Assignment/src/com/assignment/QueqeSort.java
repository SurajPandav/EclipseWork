package com.assignment;

import java.util.*;

public class QueqeSort {
    public static void sortQueue(Queue<Integer> queue) {
        if (queue.size() <= 1) return;

        Queue<Integer> leftHalf = new LinkedList<>();
        Queue<Integer> rightHalf = new LinkedList<>();

        int halfSize = queue.size() / 2;
        for (int i = 0; i < halfSize; i++) {
            leftHalf.add(queue.poll());
        }

        while (!queue.isEmpty()) {
            rightHalf.add(queue.poll());
        }

        sortQueue(leftHalf);
        sortQueue(rightHalf);
        merge(queue, leftHalf, rightHalf);
    }

    private static void merge(Queue<Integer> queue, Queue<Integer> left, Queue<Integer> right) {
        while (!left.isEmpty() && !right.isEmpty()) {
            if (left.peek() <= right.peek()) {
                queue.add(left.poll());
            } else {
                queue.add(right.poll());
            }
        }

        while (!left.isEmpty()) {
            queue.add(left.poll());
        }

        while (!right.isEmpty()) {
            queue.add(right.poll());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(4);
        queue.add(2);
        queue.add(1);
        queue.add(3);

        sortQueue(queue);

        // Print sorted queue
        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }
    }
}