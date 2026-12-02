package ch05.obj.setter;

// ============================================================
// [실습예제 5-4] Getter/Setter 구현
// 포인트 : setter에서 값을 검사해 잘못된 값을 막아요
// ============================================================
public class CreditCard {
    public String owner;
    private long number;
    private int point;
    private int balance;

    public void use(int amount) {
        balance -= amount;
    }

    public void payBill(int amount) {
        balance += amount;
        addPoint(amount);
    }

    private void addPoint(int amount) {
        point += amount / 1000;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        if (number < 1000_0000_0000_0000L) {
            System.err.println("잘못된 카드번호 입니다.");
            return;
        }
        this.number = number;
    }

    public int getPoint() { return point; }

    public void setPoint(int point) { this.point = point; }

    public int getBalance() { return balance; }

    public void setBalance(int balance) { this.balance = balance; }
}
