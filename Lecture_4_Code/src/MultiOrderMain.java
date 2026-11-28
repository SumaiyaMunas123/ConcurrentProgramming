public class MultiOrderMain {
    public static void main(String[] args) {
        MultiOrder multiOrder= new MultiOrder(5);
        Thread[] producers= new Thread[5];
        Thread[] consumers = new Thread[5];

        for(int i=0; i< producers.length; i++){
            producers[i]= new Thread(()->{
                for(int j=0; j<5; j++){
                    multiOrder.placeOrder("Food "+j);
                }
            },"Producer "+i);
            producers[i].start();
        }

        for(int i=0; i< consumers.length; i++){
            consumers[i]= new Thread(()->{
                for(int j=0; j<5; j++){
                    multiOrder.takeOrder();
                }
            },"Consumer "+i);
            consumers[i].start();
        }
    }
}
