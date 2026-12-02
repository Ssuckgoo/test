package ch06.inheritance.access;

// ============================================================
// [실습예제 6-6] 은행계좌 상위 클래스
// 포인트 : 네 가지 접근 지정자가 모두 들어 있어요
// ============================================================
import java.util.Date;

public class Account {
    public String name;
    protected Date open;
    int number; // default(package)
    private long balance;

    protected Account(String name, int number) {
        this.name = name;
        this.number = number;
        this.open = new Date();
    }

    public long deposit(long amount) {
        return balance += amount;
    }

    public long withdraw(long amount) {
        return balance -= amount;
    }

    public long checkBalance() {
        System.out.println(name + " 계좌번호 " + number + ", 잔액 " + balance);
        return balance;
    }
}
