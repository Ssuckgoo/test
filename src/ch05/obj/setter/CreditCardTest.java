package ch05.obj.setter;

// ============================================================
// [실습예제 5-5] Getter/Setter 호출
// 포인트 : 같은 클래스라도 객체마다 값은 따로예요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   박상원 카드번호: 2378764376349825
//   박상원 현재잔액: -50000
//   박상원 포인트: 50
//   이문희 카드번호: 6456987645216838
//   이문희 현재잔액: 50000
//   이문희 포인트: 100
// ============================================================
public class CreditCardTest {
    public static void main(String[] args) {
        CreditCard parkCard = new CreditCard();
        CreditCard leeCard = new CreditCard();
        parkCard.owner = "박상원";
        parkCard.setNumber(2378_7643_7634_9825L);
        leeCard.owner = "이문희";
        leeCard.setNumber(6456_9876_4521_6838L);
        parkCard.use(100000);
        leeCard.use(50000);
        parkCard.payBill(50000);
        leeCard.payBill(100000);
        System.out.println("박상원 카드번호: " + parkCard.getNumber());
        System.out.println("박상원 현재잔액: " + parkCard.getBalance());
        System.out.println("박상원 포인트: " + parkCard.getPoint());
        System.out.println("이문희 카드번호: " + leeCard.getNumber());
        System.out.println("이문희 현재잔액: " + leeCard.getBalance());
        System.out.println("이문희 포인트: " + leeCard.getPoint());
    }
}
