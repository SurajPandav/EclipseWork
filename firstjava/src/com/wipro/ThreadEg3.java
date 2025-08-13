package com.wipro;

class ThreadA{
	public synchronized void print1_10() {
		System.out.println("Run Started");
		try {
		for(int i=1;i<=5;i++) {
			Thread.sleep(1000);
			System.out.println("i = " + i);
		}
		}catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		System.out.println("Run Ended");
	}	
}

class ThreadB extends Thread{
	
	ThreadA ta;
	
	public ThreadB(ThreadA ta)
	{
		this.ta=ta;
	}
	
	public void run()
	{
		ta.print1_10();
	}
}


public class ThreadEg3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Main started");
		
		ThreadA ta=new ThreadA();
		
		ThreadB t1=new ThreadB(ta);
		
		t1.start();
		
		
		ThreadB t2=new ThreadB(ta);
		
		t2.start();
		
		System.out.println("Main Ended");
	}

}
