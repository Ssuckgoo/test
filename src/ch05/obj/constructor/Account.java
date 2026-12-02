package ch05.obj.constructor;

// ============================================================
// [실습예제 5-9] this()로 다른 생성자 호출
// 포인트 : this(...)는 생성자의 첫 문장이어야 해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   act1: 최아진 0
//   act2: 송혜민 1000000
//   act3: 김서현 200000
// ============================================================
public class Account {
    public String owner;
    public long balance;

    public Account(String owner) {
        this.owner = owner;
    }

    public Account(long balance) {
        this.balance = balance;
    }

    public Account(String owner, long balance) {
        this(owner);
        this.balance = balance;
    }

    public static void main(String[] args) {
        Account act1 = new Account("최아진");
        Account act2 = new Account(1000000);
        act2.owner = "송혜민";
        Account act3 = new Account("김서현", 200000);
        System.out.printf("act1: %s %d%n", act1.owner, act1.balance);
        System.out.printf("act2: %s %d%n", act2.owner, act2.balance);
        System.out.printf("act3: %s %d%n", act3.owner, act3.balance);
    }
}
