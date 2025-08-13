package com.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class LambdaEg {
public static void main(String [] args) {
	//Java 8 - 1
			Runnable r1 = () -> {
				Task task = new Task();
				task.print();
			};
			Thread t1 = new Thread(r1);
			t1.start();
			
			//Java 8 - 2
			Thread t2 = new Thread(() -> {
				Task task = new Task();
				task.print();
			});
			t2.start();
			
			//Java8 - 3
			new Thread(() -> {
				Task task = new Task();
				task.print();
			}).start();
			
			//Java 8 - 4
			new Thread(() -> {
				new Task().print();
			}).start();	
			
			//Java 8 - 5  Method Reference
			new Thread(new Task()::print).start();
			
			
			
			
			
			User u1 = new User(11,"Arun","arun@gmail.com");
			User u2 = new User(12,"Bala","bala@gmail.com");
			User u3 = new User(13,"Chitra","chitra@gmail.com");
			
			List<User> ulist = new ArrayList<User>();
			ulist.add(u1);
			ulist.add(u2);
			ulist.add(u3);
			
			//System.out.println(ulist);
			
			/*Iterator<User> ui = ulist.iterator();
			while(ui.hasNext()) {
				System.out.println(ui.next());
			}*/
			
			ulist.forEach(li->System.out.println(li));
			
			
			
			Supplier<User> s = () -> {
				return new User(111, "Mona", "mona@gmail.com");
			};
			System.out.println(s.get());

			Supplier<Integer> s1 = () -> {
				return 123;
			};
			System.out.println(s1.get());

			System.out.println("*****************");

			Function<Integer, String> f = (num) -> {
				if (num % 2 == 0) {
					return num + " is even .";
				} else {
					return num + " is odd.";
				}
			};
			System.out.println(f.apply(50));

			
			
			//Java 7 -1
			//Task task = new Task();
			//task.print();
			
			//Java 7 - 2
			//MyTaskThread mtt = new MyTaskThread();
			//Thread t = new Thread(mtt);
			//t.start();
			
			//Java 7 - 3  Annonyomus Class
			/*Runnable r = new Runnable() {
				
				@Override
				public void run() {
					Task task = new Task();
					task.print();			
				}
			};
			Thread t = new Thread(r);
			t.start();
		*/
	
	
	
	
	
	
	
	
	/*
	//Task task =new Task();
	//task.print();
	
//	MyTaskThread mtt=new MyTaskThread()
			
		//	Thread t=new Thread(mtt);
	//t.start();
	
	Runnable r= new Runnable() {
		
		public void run() {
			Task task=new Task();
			task.print();
		}
	};
	
	Thread t=new Thread(r);
	t.start();*/
}
}
