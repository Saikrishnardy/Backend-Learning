class MyTask extends Thread {
    @Override
    public void run() {
        System.out.println("Task is running");
        System.out.println("Thread name: " + Thread.currentThread().getName());
    }
}

class DownloadTask extends Thread {
    @Override
    public void run() {
        System.out.println("Downloading file...");

        System.out.println("Thread: " + Thread.currentThread().getName());
    }
}

class EmailTask extends Thread {
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
        System.out.println("Sending email...");
        System.out.println("Thread: " + Thread.currentThread().getName());
    }
}

class PrintTask implements Runnable {
    public void run() {
        System.out.println("Printing document...");
        System.out.println("Thread:" + Thread.currentThread().getName());
    }
}

class Counter {
    int count = 0;

    synchronized void increment() {
        count++;
    }
}

class MyTask1 extends Thread {
    Counter counter;

    MyTask1(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            counter.increment();
        }
    }
}
class StateTask extends Thread {

    @Override
    public void run() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
    }
}
public class Threads1 {
    public static void main(String[] args) {
        // MyTask t=new MyTask();
        // System.out.println("Main thread: "+Thread.currentThread().getName());
        // t.start();
        // DownloadTask d=new DownloadTask();
        // EmailTask e=new EmailTask();
        // d.start();
        // e.start();
        // PrintTask p=new PrintTask();
        // Thread t1=new Thread(p);
        // t1.start();
        // Counter counter = new Counter();

        // MyTask1 t2 = new MyTask1(counter);
        // MyTask1 t3 = new MyTask1(counter);

        // t2.start();
        // t3.start();
        // try{
        // t2.join();
        // t3.join();
        // }catch(InterruptedException e1){

        // }
        // System.out.println("Final count: " + counter.count);
        StateTask t4=new StateTask();
       System.out.println("State: " + t4.getState()); t4.start();
       System.out.println("State: " + t4.getState());  try{Thread.sleep(500);}catch(InterruptedException e2){

         }

        System.out.println("State: " + t4.getState());   try{t4.join();}
          catch(InterruptedException e4){}
           System.out.println("State: " + t4.getState());
    
    
    }
}
