import java.math.BigDecimal;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class BankAccount {
    private String accountNo;
    private BigDecimal balance;
    private final ReadWriteLock lock= new ReentrantReadWriteLock();
    private final Lock readerLock= lock.readLock();// used by the readers
    private final Lock writerLock= lock.writeLock();// used by the writers


    public BankAccount(String accountNo, BigDecimal balance){
        this.accountNo=accountNo;
        this.balance=balance;
    }

    public BigDecimal getBalance(){
        readerLock.lock(); // reader will acquire the lock
        try{
            // read the balance
            System.out.println(Thread.currentThread().getName()+ " Reading....");
            Thread.sleep(100);
            return balance;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            readerLock.unlock();//
        }
    }

    public void deposit(BigDecimal amount){
        writerLock.lock();// writer will acquire the lock
        try{
            if(amount.doubleValue()>0){// check if amount is > 0
                this.balance= this.balance.add(amount);
                System.out.println(Thread.currentThread().getName()+ " Deposited "+ amount+ " Current Balance= "+balance);
            }else{
                System.out.println("Invalid Amount");
            }
        }finally {
            writerLock.unlock();
        }
    }

    public void withdraw(BigDecimal amount){
        writerLock.lock();
        try{
            if(balance.compareTo(amount)>=0){// balance greater than or equal to zero
                this.balance= this.balance.subtract(amount);
                System.out.println(Thread.currentThread().getName()+ " Withdrawn "+ amount+ " Current Balance= "+balance);

            }else{
                System.out.println("Insufficient Balance");
            }
        }finally {
            writerLock.unlock();
        }
    }
}
