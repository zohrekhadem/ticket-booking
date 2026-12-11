package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//    static void main() throws InterruptedException {
//
//    Thread t1=new Thread(()->{
//        try {
//            Thread.sleep(5000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        System.out.println("task1");
//
//    } );
//
//    Thread t2=new Thread(()-> {
//        System.out.println("task2");
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//    });
//
//    Thread t3=new Thread(()-> {
//  System.out.println("task3");
//        try {
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//    });
//
//    t1.start();
//    t2.start();
//    t3.start();
//
//        t1.join();
//        t2.join();
//        t3.join();
//    }
    //*************************************race Condition
    static void main() throws InterruptedException {
        Test map=new Test();
        Thread thread1=new Thread(getRunableTread1(map));
        Thread thread2=new Thread(getRunableTread1(map));

        thread1.start();
        thread2.start();
        thread1.join();
         thread2.join();

        System.out.println("count"+map.getCounter());
    }

     private  static Runnable getRunableTread1(Test test){
        return ()->{
            for(int i=0;i<5;i++){
                try {
                    Thread.sleep(i*100);
                    test.count();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                test.count();
            }


        };
     }
}

class Test{
int counter;
public  int count(){
    counter++;
    return counter;
}

    public int getCounter() {
        return counter;
    }
}
