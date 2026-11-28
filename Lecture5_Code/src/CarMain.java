public class CarMain {
    public static void main(String[] args) {
        ParkingSlot parkingSlot= new ParkingSlot();
        Thread thread= new Thread(()->{
            for(int i=1; i<=5; i++){
                String car= "Car "+i;
                parkingSlot.carPark(car);
            }
        });
        thread.start();
    }
}
