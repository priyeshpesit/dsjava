package scheduler;

import java.time.*;

public class SimpleThread extends Thread {
	private int value;

	public SimpleThread(int num) {
		this.value = num;
		start();
		
	}

	public void run() {
		Thread.currentThread().setName("Thread : " + this.value);
		while (true) {
			synchronized (this) {
				//System.out.println( Thread.currentThread().getName() + java.time.LocalDateTime.now());
				try {
					wait();
				} catch (InterruptedException e) {
					throw new RuntimeException(e);
				}
			    System.out.print("\n" + Thread.currentThread().getName());
				System.out.print( "   :"+value + " ");
			}
		}
	}
}