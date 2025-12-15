package lab14;

import java.util.Random;

//Bank Account class (shared resource)
class BankAccount {
 private int balance = 1000; // initial balance

 // Synchronized deposit method
 public synchronized void deposit(int amount) {
     balance += amount;
     System.out.println(Thread.currentThread().getName() +
             " deposited: " + amount + " | Balance: " + balance);
 }

 // Synchronized withdrawal method
 public synchronized void withdraw(int amount) {
     if (balance >= amount) {
         balance -= amount;
         System.out.println(Thread.currentThread().getName() +
                 " withdrew: " + amount + " | Balance: " + balance);
     } else {
         System.out.println(Thread.currentThread().getName() +
                 " tried to withdraw: " + amount +
                 " | Insufficient balance: " + balance);
     }
 }

 public int getBalance() {
     return balance;
 }
}

//Client thread
class ClientThread extends Thread {
 private BankAccount account;
 private Random random = new Random();

 ClientThread(BankAccount account, String name) {
     super(name);
     this.account = account;
 }

 public void run() {
     for (int i = 0; i < 5; i++) {
         int amount = random.nextInt(500) + 1;

         if (random.nextBoolean()) {
             account.deposit(amount);
         } else {
             account.withdraw(amount);
         }

         try {
             Thread.sleep(200);
         } catch (InterruptedException e) {
             System.out.println(e);
         }
     }
 }
}

//Main class
public class BankTransactionLab {
 public static void main(String[] args) {

     BankAccount account = new BankAccount();

     // Creating client threads
     ClientThread c1 = new ClientThread(account, "Client-1");
     ClientThread c2 = new ClientThread(account, "Client-2");
     ClientThread c3 = new ClientThread(account, "Client-3");

     // Start threads
     c1.start();
     c2.start();
     c3.start();

     // Wait for all threads to complete
     try {
         c1.join();
         c2.join();
         c3.join();
     } catch (InterruptedException e) {
         System.out.println(e);
     }

     System.out.println("\nFinal Account Balance: " + account.getBalance());
 }
}