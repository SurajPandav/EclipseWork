package com.wipro.sorts;

import java.util.Arrays;

public class QuickSort {

	public static void main(String[] args) {
		int[] myArray = { 4, 2, 6, 7, 5, 1, 3 };
		// 1, 2, 3, 4, 5, 6, 7
		int retrunIndex = pivot(myArray, 0, 6);
		System.out.println(retrunIndex);

		quickSort(myArray);
		System.out.println(Arrays.toString(myArray));
	}

	private static void quickSort(int[] myArray) {
		quickSortHelper(myArray, 0, myArray.length - 1);

	}

	private static void quickSortHelper(int[] myArray, int left, int right) {
		if (left < right) {
			int pivotIndex = pivot(myArray, left, right);
			quickSortHelper(myArray, left, pivotIndex - 1);
			quickSortHelper(myArray, pivotIndex + 1, right);
		}

	}

	private static int pivot(int[] myArray, int pivotIndex, int endIndex) {
		int index = pivotIndex;

		for (int i = pivotIndex + 1; i <= endIndex; i++) {
			if (myArray[i] < myArray[pivotIndex]) {
				index++;
				swap(myArray, index, i);
			}
		}
		swap(myArray, pivotIndex, index);

		return index;
	}

	private static void swap(int[] array, int firstIndex, int secondIndex) {
		int temp = array[firstIndex];
		array[firstIndex] = array[secondIndex];
		array[secondIndex] = temp;
	}

}
