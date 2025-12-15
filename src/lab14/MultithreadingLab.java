package lab14;

//Thread that prints numbers from 1 to 10
class NumberThread extends Thread {
 public void run() {
     for (int i = 1; i <= 10; i++) {
         System.out.println("Number: " + i);
         try {
             Thread.sleep(100); // Pause to observe concurrency
         } catch (InterruptedException e) {
             System.out.println(e);
         }
     }
 }
}

//Runnable that prints squares of numbers from 1 to 10
class SquareRunnable implements Runnable {
 public void run() {
     for (int i = 1; i <= 10; i++) {
         System.out.println("Square: " + (i * i));
         try {
             Thread.sleep(100); // Pause to observe concurrency
         } catch (InterruptedException e) {
             System.out.println(e);
         }
     }
 }
}

//Main class
public class MultithreadingLab {
 public static void main(String[] args) {

     // Creating threads
     NumberThread t1 = new NumberThread();
     Thread t2 = new Thread(new SquareRunnable());

     // Starting threads
     t1.start();
     t2.start();
 }
}

