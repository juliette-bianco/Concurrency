package mypackage;

public class MessageLoop implements Runnable {

	String message[] = { "1. All that is gold does not glitter, Not all those who wander are lost" ,
			"2. The old that is strong does not wither, Deep roots are not reached by the frost",
			"3. From the ashes a fire shall be woken, A light from the shadows shall spring",
			"4. Some long message, so that i can see it is complete, it is what it is, haha" };
	
	@Override
	public void run() {
		
		
		for (int i = 0; i < message.length; i++) {
			try {
			  	// Pause for 850 milliseconds
				Thread.sleep(850);
			} catch (InterruptedException e) {
			 	// We've been interrupted: leave thread.
			 	return;
			}
			// message
	  	    System.out.print(Thread.currentThread().getName() + " : ");
	  	    System.out.println(message[i]);
		}
	}
}
