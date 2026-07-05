public class Thread01 extends Thread {

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("Thread executing");
    }

    public static void main(String[] args) {

        Thread01 t1 = new Thread01();
        Thread01 t2 = new Thread01();
        Thread01 t3 = new Thread01();

        t1.start();
        t2.start();
        t3.start();
    }
}

/*
 * Task will go inside the run() method.
 * Threads are lightweight units of a process.
 */