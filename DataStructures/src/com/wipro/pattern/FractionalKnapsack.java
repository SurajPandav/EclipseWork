package com.wipro.pattern;

import java.util.Arrays;

class Item{
	int weight;
	int profit;
	double ratio;
	public Item(int weight, int profit) {
		
		this.weight = weight;
		this.profit = profit;
		this.ratio = (double)profit/weight;
	}	
}


public class FractionalKnapsack {

	public static void main(String[] args) {
			Item[] item = {
					new Item(2,10),
					new Item(3,5),
					new Item(5,15),
					new Item(7,7),
					new Item(1,6),
					new Item(4,18),
					new Item(1,3)					
			};
			int capacity =15;
			double maxProfit=getMaxProfit(item, capacity);
			System.out.println("Max Profit " + maxProfit);

	}

	private static double getMaxProfit(Item[] item, int capacity) {
		Arrays.sort(item ,(a,b) -> Double.compare(b.ratio, a.ratio));
		
		double totalProfit =0;
		int currWeight=0;
		
		for(Item it:item) {
			if(currWeight+it.weight<=capacity) {
				currWeight+=it.weight;
				
				totalProfit+=it.profit;
			}
			else {
				int remCapacity=capacity-currWeight;
				totalProfit+=it.profit*((double)remCapacity/it.weight);
				break;
			}
		
		}
		
		
		
		return totalProfit;
	}

}