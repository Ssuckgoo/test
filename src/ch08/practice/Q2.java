package ch08.practice;

// 문제.
// 사용자 정의 예외
// 잔액보다 큰 금액을 출금하면 LackMoneyException을 발생시키는 withdraw(int money)를 만드세요. 잔액은 10000원입니다.
public class Q2 {
    static class LackMoneyException extends Exception {
        LackMoneyException(String msg) { super(msg); }
    }

    static int balance = 10000;

    static void withdraw(int money) throws LackMoneyException {
        if (money > balance) {
            throw new LackMoneyException("잔액이 부족해요. 잔액: " + balance);
        }
        balance -= money;
        System.out.println("출금 완료. 잔액: " + balance);
    }

    public static void main(String[] args) {
        try {
            withdraw(3000);
            withdraw(9000);
        } catch (LackMoneyException e) {
            System.out.println(e.getMessage());
        }
    }
}
