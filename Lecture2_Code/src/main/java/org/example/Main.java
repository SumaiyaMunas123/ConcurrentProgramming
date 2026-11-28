package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Thread thread1 = new Thread(()->{
            for(int i=0; i<5; i++){
                System.out.println(Thread.currentThread().getName() +"- " + i);
            }

        },"Thread1");
        Thread thread2 = new Thread(()->{
            for(int i=0; i<5; i++){
                System.out.println(Thread.currentThread().getName()+"- " + i);
            }

        },"Thread2");

        Thread thread3 = new Thread(()->{
            for(int i=0; i<5; i++){
                System.out.println(Thread.currentThread().getName() +"- " + i);
            }

        },"Thread3");

        System.out.println(thread1.getPriority());
        thread1.setPriority(Thread.MIN_PRIORITY);
        thread2.setPriority(Thread.NORM_PRIORITY);
        thread3.setPriority(Thread.MAX_PRIORITY);


        thread1.start();
        thread2.start();
        thread3.start();
    }
}