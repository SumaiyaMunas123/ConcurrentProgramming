import java.util.concurrent.Semaphore;

public class ParkingSlot {

    private final Semaphore slot= new Semaphore(1);


    public void carPark(String car){
        try{
            slot.acquire();
            System.out.println(car +"- Parked");
            Thread.sleep(2000);
            System.out.println(car + "- Leaving");
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }finally {
            slot.release();
        }
    }
}
