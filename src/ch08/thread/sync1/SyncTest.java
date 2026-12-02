package ch08.thread.sync1;

// ============================================================
// [실습예제 8-14] 동기화하지 않은 공유 계좌
// 포인트 : 두 스레드가 동시에 인출하면 잔액이 음수가 될 수 있어요
// 참고 : 결과는 실행할 때마다 달라져요
// 참고 : 잔액이 음수가 될 때까지 반복해요. 오래 걸리면 실행을 중지하세요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   [Thread-0] [Thread-1] 7000원 입금하여 현재잔액 12000원입니다.
//   5000원 입금하여 현재잔액 5000원입니다.
//   잔고가 부족하여 인출할 수 없습니다.
//   [Thread-1] 4000원 입금하여 현재잔액 16000원입니다.
//   10000원 인출하여 현재잔액 8000원입니다.
//   [Thread-0] 3000원 입금하여 현재잔액 11000원입니다.
//   8000원 인출하여 현재잔액 8000원입니다.
//   [Thread-1] 7000원 입금하여 현재잔액 18000원입니다.
//   6000원 인출하여 현재잔액 4000원입니다.
//   [Thread-0] 6000원 입금하여 현재잔액 10000원입니다.
//   잔고가 부족하여 인출할 수 없습니다.
//   [Thread-0] 5000원 입금하여 현재잔액 15000원입니다.
//   14000원 인출하여 현재잔액 4000원입니다.
//   [Thread-1] 6000원 입금하여 현재잔액 21000원입니다.
//   10000원 인출하여 현재잔액 9000원입니다.
//   [Thread-0] 5000원 입금하여 현재잔액 14000원입니다.
//   12000원 인출하여 현재잔액 9000원입니다.
//   [Thread-1] 5000원 입금하여 현재잔액 19000원입니다.
//   10000원 인출하여 현재잔액 -1000원입니다.
//   10000원 인출하여 현재잔액 -1000원입니다.
//   [Thread-0] 잔액 -1000 -> 오류 발생
//   [Thread-1] 잔액 -1000 -> 오류 발생
// ============================================================
import java.util.Random;

class BankAccount {
    int balance = 0;

    public void withdraw(int money) {
        if (money > 0 && balance >= money) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
            }
            balance -= money;
            System.out.printf("%d원 인출하여 현재잔액 %d원입니다.%n", money, balance);
        } else {
            System.out.println("잔고가 부족하여 인출할 수 없습니다.");
        }
    }

    public void deposit(int money) {
        if (money > 0) {
            balance += money;
            System.out.printf("%d원 입금하여 현재잔액 %d원입니다.%n", money, balance);
        }
    }
}

public class SyncTest implements Runnable {
    BankAccount act = new BankAccount();

    public void run() {
        Random rnd = new Random();
        while (true) {
            int amount = (rnd.nextInt(10) + 1) * 1000;
            System.out.printf("[%s] ", Thread.currentThread().getName());
            act.deposit(amount);
            act.withdraw(amount * 2);
            if (act.balance < 0) {
                System.out.printf("[%s] 잔액 %d -> 오류 발생%n",
                        Thread.currentThread().getName(), act.balance);
                return;
            }
        }
    }

    public static void main(String[] args) {
        Runnable r = new SyncTest();
        new Thread(r).start();
        new Thread(r).start();
    }
}
