package com.wipro.pattern;

import java.util.ArrayList;

class Job {
	char id;
	int deadline;
	int profit;

	public Job(char id, int deadline, int profit) {
		this.id = id;
		this.deadline = deadline;
		this.profit = profit;

	}

}

public class JobSequence {

	public static void main(String[] args) {
		ArrayList<Job> jobs = new ArrayList<>();
		jobs.add(new Job('1', 3, 35));
		jobs.add(new Job('2', 4, 30));
		jobs.add(new Job('3', 4, 25));
		jobs.add(new Job('4', 2, 20));
		jobs.add(new Job('5', 3, 15));
		jobs.add(new Job('6', 1, 12));

		doJobSequence(jobs);
	}

	private static void doJobSequence(ArrayList<Job> jobs) {
		jobs.sort((a, b) -> b.profit - a.profit);

		int maxDeadLine = Integer.MIN_VALUE;
		for (Job job : jobs) {
			maxDeadLine = Math.max(maxDeadLine, job.deadline);
		}

		boolean[] filledSlots = new boolean[maxDeadLine];

		Job[] results = new Job[maxDeadLine];
		
		int totalprofit=0;
		
		for (Job job : jobs) {
			for (int i = job.deadline - 1; i >= 0; i--) {
				if (!filledSlots[i]) {
					filledSlots[i] = true;
					results[i] = job;
					totalprofit+=job.profit;
					break;
				}
			}
		}
		System.out.println("Total profit after sequencing");
		for(Job job: results) {
			System.out.println("job:"+job.id +" profit:"+job.profit);
		}
		
		System.out.println("totalprofit" +totalprofit );
	}
}