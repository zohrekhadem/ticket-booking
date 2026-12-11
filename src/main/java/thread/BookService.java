package thread;

public class BookService {
    private final String[] seats = new String[100];

    public  synchronized boolean checkSeat(String userId) throws InterruptedException {
        for (int i = 0; i < 100; i++) {
            if (seats[i] == null) {
                Thread.sleep(1);
//                synchronized (this) {
                    seats[i] = userId;
//                }
                return true;
            }
        }
            return false;
        }
    }
