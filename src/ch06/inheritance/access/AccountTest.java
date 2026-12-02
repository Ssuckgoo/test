package ch06.inheritance.access;

// ============================================================
// [실습예제 6-8] 같은 패키지의 비하위 클래스
// 포인트 : 상속이 없어도 같은 패키지면 protected/default 접근 가능
// 참고 : 개설 일시는 실행한 시각에 따라 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   정인영 계좌번호 123567834, 잔액 46000
//   정인영
//   Tue Dec 01 22:49:33 KST 2026
//   123567834
// ============================================================
public class AccountTest {
    public static void main(String[] args) {
        SavingAccount myAccount = new SavingAccount("정인영", 123567834, 0.32);
        myAccount.deposit(50000);
        myAccount.withdraw(4000);
        myAccount.checkBalance();
        System.out.println(myAccount.name); // public 가능
        System.out.println(myAccount.open); // protected: 같은 패키지 가능
        System.out.println(myAccount.number); // default: 같은 패키지 가능
        // System.out.println(myAccount.balance); // private 불가
    }
}
