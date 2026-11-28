import java.math.BigDecimal;

public class BankAccountMain {
    public static void main(String[] args) {
        BankAccount bankAccount= new BankAccount("463640",new BigDecimal(10000));
        Thread[] readers= new Thread[5];

        for(int i=0; i<readers.length; i++) {
            readers[i] = new Thread(() -> {
                bankAccount.getBalance();
            }, "Reader " + i);
            readers[i].start();
        }

            Thread writer1= new Thread(()->{
                bankAccount.deposit(new BigDecimal(1000));
            }, "Writer 1");

            Thread writer2= new Thread(()->{
                bankAccount.withdraw(new BigDecimal(2000));
            }, "Writer 2");
            Thread writer3= new Thread(()->{
                bankAccount.deposit(new BigDecimal(500));
            }, "Writer 3");

            writer1.start();
            writer2.start();
            writer3.start();
            try {
                for (Thread reader : readers) {
                    reader.join();
                }
                writer1.join();
                writer2.join();
                writer3.join();
            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }
        System.out.println("Final Balance = "+ bankAccount.getBalance());
    }
}
