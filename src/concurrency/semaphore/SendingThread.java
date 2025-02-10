package concurrency.semaphore;

import java.util.concurrent.Semaphore;

public class SendingThread extends Thread{
	  Semaphore semaphore = null;

	  public SendingThread(Semaphore semaphore){
	    this.semaphore = semaphore;
	  }

	  public void run(){
	    while(true){
	      //do something, then signal
	    	try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    	System.out.println(" do something");
	      this.semaphore.tryAcquire();

	    }
	  }
	}
