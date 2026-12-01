package org.example;

import java.util.concurrent.Phaser;

public class OrderPreparation {
    public static void main(String[] args) {
        Phaser phaser = new Phaser(3);

        for (int i = 1; i <= 3; i++) {
            int chefId = i;
            Thread chef = new Thread(() -> {
                try {
                    // phase 0 - Preparing ingredients
                    System.out.println(Thread.currentThread().getName() + " Started Preparing Ingredients");
                    Thread.sleep(500);
                    System.out.println(Thread.currentThread().getName() + " Finished Preparing Ingredients");
                    phaser.arriveAndAwaitAdvance();
                    // phase 1- Cooking
//                    if(chefId==1){
//                        phaser.register();// notifies new party added but no seperate thread creation
//                        // thread creation for chef 4
//                        new Thread(()->{
//                            System.out.println(Thread.currentThread().getName()+
//                                    " Joined in Phase 1 for Cooking");
//                            try {
//                                Thread.sleep(500);
//                            } catch (InterruptedException e) {
//                                throw new RuntimeException(e);
//                            }
//                            System.out.println(Thread.currentThread().getName()+
//                                    " Completed Cooking and Leaves");
//                            phaser.arriveAndDeregister();
//                        },"Chef 4").start();
//                    }
                    if (chefId == 1) {
                        phaser.bulkRegister(2);
                        for (int j = 4; j < 6; j++) {
                            int newChefId=j;
                            new Thread(() -> {
                                System.out.println(Thread.currentThread().getName()+
                                        " Joined in Phase 1 for Cooking");
                                try {
                                    Thread.sleep(500);// cooking time
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                System.out.println(Thread.currentThread().getName()+
                                        " Completed Cooking");
                                phaser.arriveAndDeregister();// chef 4 and 5 completes and deregisters

                            },"Chef "+ newChefId).start();
                        }
                    }
                    System.out.println(Thread.currentThread().getName() + " Started Cooking");
                    Thread.sleep(500);// cooking time
                    System.out.println(Thread.currentThread().getName() + " Finished Cooking");
                    phaser.arriveAndDeregister();

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }, "Chef " + chefId);
            chef.start();
        }
    }
}
