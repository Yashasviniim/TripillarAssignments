package MODULE5;

class NumberPrinter {

    synchronized void printNumbers(int start) {

        for(int i=start;i<=10;i+=2) {
            System.out.println(Thread.currentThread().getName() + " : " + i);
        }
    }
}

public class AlternateThreads {

    public static void main(String[] args) {

        NumberPrinter np = new NumberPrinter();

        Thread t1 = new Thread(() -> np.printNumbers(1));
        Thread t2 = new Thread(() -> np.printNumbers(2));

        t1.start();
        t2.start();
    }
}