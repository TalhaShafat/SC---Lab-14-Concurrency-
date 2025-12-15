package lab14;

import java.util.concurrent.CopyOnWriteArrayList;

//Writer thread
class WriterThread extends Thread {
 CopyOnWriteArrayList<String> list;

 WriterThread(CopyOnWriteArrayList<String> list) {
     this.list = list;
 }

 public void run() {
     for (int i = 1; i <= 5; i++) {
         list.add("Item " + i + " added by " + Thread.currentThread().getName());
         try {
             Thread.sleep(100);
         } catch (InterruptedException e) {
             System.out.println(e);
         }
     }
 }
}

//Reader thread
class ReaderThread extends Thread {
 CopyOnWriteArrayList<String> list;

 ReaderThread(CopyOnWriteArrayList<String> list) {
     this.list = list;
 }

 public void run() {
     for (String item : list) {
         System.out.println(Thread.currentThread().getName() + " reads: " + item);
         try {
             Thread.sleep(100);
         } catch (InterruptedException e) {
             System.out.println(e);
         }
     }
 }
}

//Main class
public class ConcurrentDataStructuresLab {
	public static void main(String[] args) {

	    CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();

	    WriterThread w1 = new WriterThread(sharedList);
	    WriterThread w2 = new WriterThread(sharedList);
	    ReaderThread r1 = new ReaderThread(sharedList);
	    ReaderThread r2 = new ReaderThread(sharedList);

	    // Start writers first
	    w1.start();
	    w2.start();

	    // Allow writers to add data
	    try {
	        Thread.sleep(300);
	    } catch (InterruptedException e) {
	        System.out.println(e);
	    }

	    // Start readers after data exists
	    r1.start();
	    r2.start();

	    // Wait for all threads
	    try {
	        w1.join();
	        w2.join();
	        r1.join();
	        r2.join();
	    } catch (InterruptedException e) {
	        System.out.println(e);
	    }

	    System.out.println("Program finished.");
	}


}