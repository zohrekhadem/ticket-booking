package thread;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ReservExample {
    private static final AtomicInteger atomicInteger=new AtomicInteger();
    static void main(String[] args) throws InterruptedException {
         List<Thread> threadList=new ArrayList<>();
         BookService bookService=new BookService();

        for(int i=0;i<1000;i++){
            String user="user"+i;
            Thread thread=new Thread(()->{
                try {
                    if(bookService.checkSeat(user)){
                            atomicInteger.getAndIncrement();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            threadList.add(thread);
            thread.start();
        }
        for(Thread thread:threadList){
            thread.join();;
        }
        System.out.println("main************"+ atomicInteger.get());
    }
}
