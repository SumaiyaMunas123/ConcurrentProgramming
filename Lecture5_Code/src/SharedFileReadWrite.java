import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedFileReadWrite {

    private String content = "Read data";

    private final ReadWriteLock lock =
            new ReentrantReadWriteLock(true);
    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();

    // Read method
    public void read() throws InterruptedException {

        readLock.lock();

        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " reads content: " + content
            );

            Thread.sleep(500);

        } finally {
            readLock.unlock();
        }
    }

    // Write method
    public void write(String newContent)
            throws InterruptedException {

        writeLock.lock();

        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " started writing"
            );

            Thread.sleep(300);
            content = newContent;

            System.out.println(
                    Thread.currentThread().getName()
                            + " wrote: " + content
            );

        } finally {
            writeLock.unlock();
        }
    }
}

