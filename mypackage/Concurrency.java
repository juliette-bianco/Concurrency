//Juliette Bianco
package mypackage;

public class Concurrency {
	public static void main (String args[]) throws InterruptedException {
		
		// create threads in main
		MessageLoop runnable = new MessageLoop ();
		Thread thread1 = new Thread(runnable);
		Thread thread2 = new Thread(runnable);
		Thread thread3 = new Thread(runnable);
		Thread thread4 = new Thread(runnable);
		
		//new variables to help switch between loops
		boolean enterLoop1 = true;
		boolean enterLoop2 = true;
		boolean enterLoop3 = true;
		boolean enterLoop4 = true;
		boolean enterLoop5 = true;
		
		// create waiting messages variable
		String waitingMessages[] = { " : Starting MessageLoop thread" ,
				" : Waiting for MessageLoop thread to finish",
				" : Continuing to wait...", " : Continuing to wait..." };
		
		// start loop for main thread
		for (int maxWaitTime = 1;  maxWaitTime <= 4;  maxWaitTime++) {
			// print wait time
			System.out.println("maxWaitTime: " + maxWaitTime + " second(s)");
			
			//print waiting messages little by little
			for (int i = 0; i < waitingMessages.length; i++) {
				// pause for half a second
				Thread.sleep(500);
				// print message
				System.out.println(Thread.currentThread().getName() + waitingMessages[i]);
			}
			
			if(enterLoop1) {
				// will not enter this loop again now
				enterLoop1 = false;
				// start thread
				thread1.start();
				// main waits
				Thread.sleep(maxWaitTime * 1000);
				// interrupt thread
				thread1.interrupt();
			}
			else if(enterLoop2) {
				// will not enter this loop again now
				enterLoop2 = false;
				// start thread
				thread2.start();
				// main waits
				Thread.sleep(maxWaitTime * 1000);
				// interrupt thread
				thread2.interrupt();
			}
			else if(enterLoop3) {
				// will not enter this loop again now
				enterLoop3 = false;
				// start thread
				thread3.start();
				// main waits
				Thread.sleep(maxWaitTime * 1000);
				// interrupt thread
				thread3.interrupt();
			}
			else if(enterLoop4) {
				// will not enter this loop again now
				enterLoop4 = false;
				// start thread
				thread4.start();
				// main waits
				Thread.sleep(maxWaitTime * 1000);
				// interrupt thread
				thread4.interrupt();
				// to print "Done!" at the end
				enterLoop5 = false;
			}
			
			if(enterLoop5) {
				System.out.println(Thread.currentThread().getName() + " : MessageLoop interrupted");
			}
			else {
				System.out.println(Thread.currentThread().getName() + " : Done!");
			}
		}
	}
}
