package multithreading;


class ATMTransaction extends Thread {

    public void run() {
        System.out.println("ATM: Cash withdrawal started");

        try {
            Thread.sleep(10000); // ATM processing time
        } catch (Exception e) {}

        System.out.println("ATM: Cash withdrawal completed");
    }
}

class SMSAlert extends Thread {

    public void run() {
        System.out.println("SMS: Sending alert...");

        try {
            Thread.sleep(5000); // SMS sending time
        } catch (Exception e) {}

        System.out.println("SMS: Alert sent successfully");
    }
}

public class ThreadDemo {
    public static void main(String[] args) {

        System.out.println("Main Thread started");

        ATMTransaction t1 = new ATMTransaction();
        SMSAlert t2 = new SMSAlert();

        t1.start();  // New thread 1
        t2.start();  // New thread 2

        System.out.println("Main Thread ended");
    }
}
