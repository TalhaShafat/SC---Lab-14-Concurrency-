package lab14;

//Shared Counter class
class Counter {
 int count = 0;

 // Synchronized method to avoid race condition
 synchronized void increment() {
     count++;
 }
}

//Thread class
class CounterThread extends Thread {
 Counter counter;

 CounterThread(Counter counter) {
     this.counter = counter;
 }

 public void run() {
     for (int i = 0; i < 100; i++) {
         counter.increment();
     }
 }
}

//Main class
public class ThreadSynchronizationLab {
 public static void main(String[] args) {

     Counter counter = new Counter();

     // Creating three threads
     CounterThread t1 = new CounterThread(counter);
     CounterThread t2 = new CounterThread(counter);
     CounterThread t3 = new CounterThread(counter);

     // Starting threads
     t1.start();
     t2.start();
     t3.start();

     // Waiting for threads to finish
     try {
         t1.join();
         t2.join();
         t3.join();
     } catch (InterruptedException e) {
         System.out.println(e);
     }

     // Final counter value
     System.out.println("Final Counter Value: " + counter.count);
 }
}