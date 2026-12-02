package ch05.obj.constructor;

// ============================================================
// [실습예제 5-8] 생성자 오버로딩
// 포인트 : 인자에 맞는 생성자가 선택돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   card1: 김철수 0
//   card2: 김문희 3452458723459845
//   card3: 김다혜 5638862786238249
// ============================================================
public class CreditCard {
    public String owner;
    private long number;

    public CreditCard(String owner) {
        this.owner = owner;
    }

    public CreditCard(long number) {
        this.number = number;
    }

    public CreditCard(String owner, long number) {
        this.owner = owner;
        this.number = number;
    }

    public long getNumber() { return number; }

    public static void main(String[] args) {
        CreditCard card1 = new CreditCard("김철수");
        CreditCard card2 = new CreditCard(3452_4587_2345_9845L);
        card2.owner = "김문희";
        CreditCard card3 = new CreditCard("김다혜", 5638_8627_8623_8249L);
        System.out.println("card1: " + card1.owner + " " + card1.getNumber());
        System.out.println("card2: " + card2.owner + " " + card2.getNumber());
        System.out.println("card3: " + card3.owner + " " + card3.getNumber());
    }
}
