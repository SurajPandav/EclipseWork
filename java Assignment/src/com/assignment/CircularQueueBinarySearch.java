package com.assignment;

public class CircularQueueBinarySearch {
	public static int search(int[] nums, int target) {
		int left = 0, right = nums.length - 1;

		while (left < right) {
			int mid = (left + right) / 2;
			if (nums[mid] > nums[right]) {
				left = mid + 1;
			} else {
				right = mid;
			}
		}
		int pivot = left;
		left = 0;
		right = nums.length - 1;

		if (target >= nums[pivot] && target <= nums[right]) {
			left = pivot;
		} else {
			right = pivot - 1;
		}
		while (left <= right) {
			int mid = (left + right) / 2;
			if (nums[mid] == target) {
				return mid;
			} else if (nums[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
		int target = 0;
		System.out.println("Index of target: " + search(nums, target));
	}
}
