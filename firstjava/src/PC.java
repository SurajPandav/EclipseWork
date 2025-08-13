class Common {
	int num;
	boolean available = false;

	public synchronized int put(int num) {
		if (available)
			try {
				wait();
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		this.num = num;
		System.out.println("From Prod :" + this.num);

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

		available = true;
		notify();
		return num;
	}

	public synchronized int get() {
		if (!available)
			try {
				wait();
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		System.out.println("From COnsumer : " + this.num);

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		available = false;
		notify();
		return num;

	}
}

class Producer extends Thread {
	Common c;

	public Producer(Common c) {
		this.c = c;
		new Thread(this, "Producer :").start();
	}

	public void run() {
		int x = 0, i = 0;
		while (x <= 10) {
			c.put(i++);
			x++;
		}
	}
}

class Consumer extends Thread {
	Common c;

	public Consumer(Common c) {
		this.c = c;
		new Thread(this, "Consumer :").start();
	}

	public void run() {
		int x = 0;
		while (x <= 10) {
			c.get();
			x++;
		}
	}
}

public class PC {

	public static void main(String[] args) {
		Common c = new Common();
		new Producer(c);
		new Consumer(c);
	}

}