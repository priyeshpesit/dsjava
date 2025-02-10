package concurrency.semaphore;

import java.util.concurrent.Semaphore;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Semaphore semaphore = new Semaphore(1);

		SendingThread sender = new SendingThread(semaphore);

		RecevingThread receiver = new RecevingThread(semaphore);

		receiver.start();
		sender.start();

	}

}
