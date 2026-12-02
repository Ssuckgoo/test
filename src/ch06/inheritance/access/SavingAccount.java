package ch06.inheritance.access;

// ============================================================
// [실습예제 6-7] 같은 패키지의 하위 클래스
// 포인트 : private만 빼고 접근할 수 있어요
// 참고 : 개설 일시는 실행한 시각에 따라 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   김희원 계좌번호 234567654, 잔액 350000
//   김희원
//   Tue Dec 01 22:49:33 KST 2026
//   234567654
// ============================================================
public class SavingAccount extends Account {
    public double rates;

    public SavingAccount(String name, int number, double rates) {
        super(name, number);
        this.rates = rates;
    }

    public static void main(String[] args) {
        SavingAccount myAccount = new SavingAccount("김희원", 234567654, 0.34);
        myAccount.deposit(400000);
        myAccount.withdraw(50000);
        myAccount.checkBalance();
        System.out.println(myAccount.name); // public
        System.out.println(myAccount.open); // protected
        System.out.println(myAccount.number); // default
        // System.out.println(myAccount.balance); // private: 불가
    }
}
