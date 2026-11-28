import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public class ReadWriteMain {
    public static void main(String[] args) {
        SharedFileReadWrite sharedFileReadWrite= new SharedFileReadWrite();
        Thread[] readers= new Thread[5];

        Thread[] writers= new Thread[5];

        for(int i=0; i< readers.length; i++) {
            readers[i] = new Thread(() -> {
                for (int j = 0; j < 5; j++) {
                    try {
                        sharedFileReadWrite.read();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }, "Reader " + i);
            readers[i].start();
        }

        for(int i=0; i< writers.length; i++) {
            writers[i] = new Thread(() -> {
                for (int j = 0; j < 5; j++) {
                    try {
                        sharedFileReadWrite.write("New Content"+j);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }


            }, "Writer " + i);
            writers[i].start();
        }
    }
}
