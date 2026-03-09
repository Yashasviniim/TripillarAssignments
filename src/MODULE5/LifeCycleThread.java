package MODULE5;

class LifeCycleThread extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {

        LifeCycleThread t = new LifeCycleThread();

        System.out.println("Thread State: " + t.getState());

        t.start();

        System.out.println("Thread State after start: " + t.getState());
    }
}
