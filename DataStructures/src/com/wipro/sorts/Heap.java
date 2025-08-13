package com.wipro.sorts;
import java.util.ArrayList;
import java.util.List;

public class Heap {

	private List<Integer> heap;

	public Heap() {
		this.heap = new ArrayList<>();
	}

	public List<Integer> getHeap() {
		return new ArrayList<>(heap);
	}

	public int leftChild(int index) {
		return (index * 2) + 1;
	}

	public int rightChild(int index) {
		return (index * 2) + 2;
	}

	public int parent(int index) {
		return (index - 1) / 2;
	}
	
	public void swap(int index1,int index2) {
		int temp = heap.get(index1);
		heap.set(index1, heap.get(index2));
		heap.set(index2, temp);
	}
	
	public void insert(int value) {
		heap.add(value);
		int current  = heap.size()-1;
		while(current > 0 && heap.get(current) > heap.get(parent(current))) {
			swap(current,parent(current));
			current = parent(current);			
		}
		
	}
	
	public Integer remove() {
		if(heap.size() == 0) {
			return null;
		}
		if(heap.size() ==1) {
			return heap.remove(0);
		}
		int maxValue = heap.get(0);
		heap.set(0, heap.remove(heap.size() -1));
		sinkDown(0);
		return maxValue;
	}

	private void sinkDown(int index) {
		int maxIndex = index;
		int leftIndex = leftChild(index);
		int rightIndex = rightChild(index);
		
		if(leftIndex < heap.size() && heap.get(leftIndex) > heap.get(maxIndex)) {
			maxIndex = leftIndex;
		}
		if(rightIndex < heap.size() && heap.get(rightIndex) > heap.get(maxIndex)) {
			maxIndex = rightIndex;
		}
		
		if(maxIndex  != index) {
			swap(index, maxIndex);
			index = maxIndex;
		}
		
	}
	
	public int search(int value) {
		for(int i=0;i<heap.size();i++)
		{
			if(heap.get(i)==value) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Heap myHeap = new Heap();
		System.out.println(myHeap.getHeap());
		
		myHeap.insert(99);
		myHeap.insert(72);
		myHeap.insert(61);
		myHeap.insert(58);
		myHeap.insert(60);
		myHeap.insert(100);
		System.out.println(myHeap.getHeap());
		
		System.out.println(myHeap.remove());
		System.out.println(myHeap.getHeap());
		
		System.out.println(myHeap.search(72));
		

	}

}