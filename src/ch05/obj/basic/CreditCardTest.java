package ch05.obj.basic;

// ============================================================
// [실습예제 5-3] 객체의 필드·메소드 참조와 접근 제한
// 포인트 : 다른 클래스에서는 public 멤버만 사용해요
// 참고 : 슬라이드에는 카드소유자가 맨 위에 있지만, 코드 순서상 마지막에 출력돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   현재 카드 사용액: -50000
//   지불액: 100000, 현재 잔액: 50000
//   보너스 포인트: 100
//   카드소유자: 홍길동
// ============================================================
public class CreditCardTest {
    public static void main(String[] args) {
        CreditCard yourCard = new CreditCard();
        yourCard.owner = "홍길동";
        // yourCard.number = 1234L; // private 필드이므로 오류
        yourCard.use(50000);
        yourCard.payBill(100000);
        System.out.println("카드소유자: " + yourCard.owner);
    }
}
