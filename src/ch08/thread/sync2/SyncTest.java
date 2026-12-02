package ch08.thread.sync2;

// ============================================================
// [실습예제 8-15] synchronized로 공유 계좌 보호
// 포인트 : 같은 this 락으로 한 번에 한 스레드만 잔액을 바꿔요
// 참고 : 결과는 실행할 때마다 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   [Thread-0] [Thread-1] 10000원 입금하여 현재잔액 10000원입니다.
//   잔고가 부족하여 인출할 수 없습니다.
//   [Thread-0] 6000원 입금하여 현재잔액 16000원입니다.
//   12000원 인출하여 현재잔액 4000원입니다.
//   [Thread-1] 4000원 입금하여 현재잔액 8000원입니다.
//   8000원 인출하여 현재잔액 0원입니다.
//   [Thread-0] 4000원 입금하여 현재잔액 4000원입니다.
//   잔고가 부족하여 인출할 수 없습니다.
//   [Thread-0] 10000원 입금하여 현재잔액 14000원입니다.
//   ... (생략) ...
//   [Thread-1] 7000원 입금하여 현재잔액 9000원입니다.
//   잔고가 부족하여 인출할 수 없습니다.
//   [Thread-1] 5000원 입금하여 현재잔액 14000원입니다.
//   10000원 인출하여 현재잔액 4000원입니다.
// ============================================================
import java.util.Random;

class BankAccount {
    int balance = 0;

    public synchronized void withdraw(int money) {
        if (money > 0 && balance >= money) {
            try { Thread.sleep(10); } catch (InterruptedException e) { }
            balance -= money;
            System.out.printf("%d원 인출하여 현재잔액 %d원입니다.%n", money, balance);
        } else {
            System.out.println("잔고가 부족하여 인출할 수 없습니다.");
        }
    }

    public void deposit(int money) {
        synchronized (this) {
            if (money > 0) {
                balance += money;
                System.out.printf("%d원 입금하여 현재잔액 %d원입니다.%n", money, balance);
            }
        }
    }
}

public class SyncTest implements Runnable {
    BankAccount act = new BankAccount();

    public void run() {
        Random rnd = new Random();
        for (int i = 0; i < 20; i++) {
            int amount = (rnd.nextInt(10) + 1) * 1000;
            System.out.printf("[%s] ", Thread.currentThread().getName());
            act.deposit(amount);
            act.withdraw(amount * 2);
        }
    }

    public static void main(String[] args) {
        Runnable r = new SyncTest();
        new Thread(r).start();
        new Thread(r).start();
    }
}
