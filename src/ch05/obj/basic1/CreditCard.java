package ch05.obj.basic1;

// ============================================================
// [실습예제 5-1] CreditCard 객체 생성과 필드 사용
// 포인트 : 같은 클래스의 main()에서는 private 필드도 접근할 수 있어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   카드번호: 3456765487655647
//   카드소유자: 홍길동
// ============================================================
public class CreditCard {
    private long number;
    public String owner;

    public static void main(String[] args) {
        CreditCard myCard = new CreditCard();
        myCard.number = 3456_7654_8765_5647L;
        myCard.owner = "홍길동";
        System.out.println("카드번호: " + myCard.number);
        System.out.println("카드소유자: " + myCard.owner);
    }
}
