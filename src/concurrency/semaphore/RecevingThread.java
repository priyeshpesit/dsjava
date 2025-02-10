package concurrency.semaphore;

import java.util.concurrent.Semaphore;

public class RecevingThread extends Thread{
	  Semaphore semaphore = null;

	  public RecevingThread(Semaphore semaphore){
	    this.semaphore = semaphore;
	  }

	  public void run(){
	    while(true){
	      this.semaphore.release();
	      System.out.println(" Recieve ");
	      try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	      //receive signal, then do something...
	    }
	  }
	}
