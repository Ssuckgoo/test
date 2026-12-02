package ch08.thread.sync3;

// ============================================================
// [실습예제 8-16] wait()/notifyAll()
// 포인트 : 조건은 if가 아니라 while로 다시 검사해요
// 참고 : 결과는 실행할 때마다 달라져요
// 참고 : 입금액이 무작위라, 한 스레드가 끝난 뒤 잔액이 모자라면 끝나지 않고 계속 기다려요
// 참고 : 계속 wait(n)만 출력되면 정상이니 실행을 직접 중지하세요(아래는 그런 경우의 예)
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   [Thread-0] 50000원 입금했습니다. balance=50000
//   [Thread-0] 30000원 인출했습니다. balance=20000
//   [Thread-0] 10000원 입금했습니다. balance=30000
//   [Thread-0] 10000원 인출했습니다. balance=20000
//   [Thread-0] 30000원 입금했습니다. balance=50000
//   [Thread-0] 50000원 인출했습니다. balance=0
//   [Thread-1] 40000원 입금했습니다. balance=40000
//   [Thread-1] - wait(1) 호출 : [Thread-1] - wait(2) 호출 : [Thread-1] - wait(3) 호출 : [Thread-1] - wait(4) 호출 : [Thread-1] - wait(5) 호출 : [Thread-1] - wait(6)
// ============================================================
import java.util.Random;

class BankAccount {
    int balance = 0;

    public synchronized void withdraw(int money) {
        if (money < 0) {
            System.out.println("잘못 입력되었습니다.");
            return;
        }
        int count = 0;
        while (balance < money) {
            try {
                count++;
                System.out.printf("[%s] - wait(%d) 호출 : ",
                        Thread.currentThread().getName(), count);
                wait(1000);
            } catch (InterruptedException e) { }
        }
        balance -= money;
        System.out.printf("[%s] %d원 인출했습니다. balance=%d%n",
                Thread.currentThread().getName(), money, balance);
    }

    public synchronized void deposit(int money) {
        if (money < 0) {
            System.out.println("잘못 입력되었습니다.");
            return;
        }
        balance += money;
        System.out.printf("[%s] %d원 입금했습니다. balance=%d%n",
                Thread.currentThread().getName(), money, balance);
        notifyAll();
    }
}

public class SyncTest implements Runnable {
    BankAccount act = new BankAccount();

    public void run() {
        Random rnd = new Random();
        for (int i = 0; i < 3; i++) {
            int depositMoney = (rnd.nextInt(5) + 1) * 10000;
            act.deposit(depositMoney);
            int withdrawMoney = (rnd.nextInt(5) + 1) * 10000;
            act.withdraw(withdrawMoney);
        }
    }

    public static void main(String[] args) {
        Runnable r = new SyncTest();
        new Thread(r).start();
        new Thread(r).start();
    }
}
