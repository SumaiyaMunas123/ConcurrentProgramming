
public class SharedFile {

    private String content = "Read data";
    private int readCount = 0;
    private int waitingWriters = 0;
    private boolean writing = false;

    // Reader entry
    public synchronized void startRead()
            throws InterruptedException {

        while (writing || waitingWriters > 0) {
            System.out.println(
                    Thread.currentThread().getName()
                            + " is waiting to read..."
            );
            wait();
        }

        readCount++;

        System.out.println(
                Thread.currentThread().getName()
                        + " started reading. Read count is " + readCount
        );
    }

    // Reader exit
    public synchronized void endRead() {

        readCount--;

        System.out.println(
                Thread.currentThread().getName()
                        + " stopped reading. Read count is " + readCount
        );

        if (readCount == 0) {
            notifyAll();
        }
    }

    // Writer entry
    public synchronized void startWrite()
            throws InterruptedException {

        waitingWriters++;

        try {
            while (writing || readCount > 0) {
                System.out.println(
                        Thread.currentThread().getName()
                                + " is waiting to write..."
                );
                wait();
            }

            writing = true;

            System.out.println(
                    Thread.currentThread().getName()
                            + " started writing"
            );

        } finally {
            waitingWriters--;
        }
    }

    // Writer exit
    public synchronized void endWrite() {

        writing = false;

        System.out.println(
                Thread.currentThread().getName()
                        + " finished writing"
        );

        notifyAll();
    }

    // Read operation
    public void read() throws InterruptedException {

        startRead();

        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " reads content: " + content
            );

            Thread.sleep(500);

        } finally {
            endRead();
        }
    }

    // Write operation
    public void write(String newContent)
            throws InterruptedException {

        startWrite();

        try {
            Thread.sleep(300);
            content = newContent;

            System.out.println(
                    Thread.currentThread().getName()
                            + " wrote: " + content
            );

        } finally {
            endWrite();
        }
    }
}
