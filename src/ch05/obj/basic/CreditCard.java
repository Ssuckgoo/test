package ch05.obj.basic;

// ============================================================
// [실습예제 5-2] CreditCard의 필드와 메소드
// 포인트 : addPoint()는 private이라 클래스 안에서만 호출할 수 있어요
// 참고 : 출력 문구는 "사용액"이지만 실제로는 잔액(balance)을 출력하므로 음수로 보여요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   현재 카드 사용액: -30000
//   지불액: 10000, 현재 잔액: -20000
//   보너스 포인트: 10
// ============================================================
public class CreditCard {
    private long number;
    public String owner;
    private int point;
    private int balance;

    public void use(int amount) {
        balance -= amount;
        System.out.println("현재 카드 사용액: " + balance);
    }

    public void payBill(int amount) {
        balance += amount;
        System.out.println("지불액: " + amount + ", 현재 잔액: " + balance);
        addPoint(amount);
    }

    private void addPoint(int amount) {
        point += amount / 1000;
        System.out.println("보너스 포인트: " + point);
    }

    public static void main(String[] args) {
        CreditCard myCard = new CreditCard();
        myCard.owner = "홍길동";
        myCard.use(30000);
        myCard.payBill(10000);
    }
}
