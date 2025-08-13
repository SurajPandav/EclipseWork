package com.assignment;

import java.util.Arrays;

public class MinHeap {

    private int[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    public MinHeap() {
        heap = new int[DEFAULT_CAPACITY];
        size = 0;
    }

    public void insert(int value) {
        ensureCapacity();
        size++;
        heap[size] = value;
        heapifyUp(size);
    }

    public int deleteMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        int minValue = heap[1];
        heap[1] = heap[size];
        size--;
        heapifyDown(1);
        return minValue;
    }

    public int getMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[1];
    }

    private void heapifyUp(int index) {
        while (index > 1 && heap[index] < heap[parent(index)]) {
            swap(index, parent(index));
            index = parent(index);
        }
    }

    private void heapifyDown(int index) {
        int smallestIndex = index;
        int leftChild = leftChild(index);
        int rightChild = rightChild(index);

        if (leftChild <= size && heap[leftChild] < heap[smallestIndex]) {
            smallestIndex = leftChild;
        }
        if (rightChild <= size && heap[rightChild] < heap[smallestIndex]) {
            smallestIndex = rightChild;
        }

        if (smallestIndex != index) {
            swap(index, smallestIndex);
            heapifyDown(smallestIndex);
        }
    }

    private void ensureCapacity() {
        if (size == heap.length - 1) {
            heap = Arrays.copyOf(heap, heap.length * 2);
        }
    }

    private boolean isEmpty() {
        return size == 0;
    }

    private int parent(int index) {
        return index / 2;
    }

    private int leftChild(int index) {
        return 2 * index;
    }

    private int rightChild(int index) {
        return 2 * index + 1;
    }

    private void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();
        minHeap.insert(10);
        minHeap.insert(5);
        minHeap.insert(12);
        minHeap.insert(3);

        System.out.println("Minimum element: " + minHeap.getMin());

        minHeap.deleteMin();
        System.out.println("Minimum element after deletion: " + minHeap.getMin());
    }
}
