package ch06.inheritance.control;

// ============================================================
// [실습예제 6-9] 다른 패키지의 하위 클래스
// 포인트 : protected는 상속된 자기 쪽 멤버로만 접근해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   김희원 계좌번호 234567654, 잔액 200000
//   김희원
//   이민정 계좌번호 87542356, 잔액 700000
//   이민정
// ============================================================
import ch06.inheritance.access.Account;
import ch06.inheritance.access.SavingAccount;

public class CheckAccount extends Account {
    long minimum;

    public CheckAccount(String name, int number, long minimum) {
        super(name, number);
        this.minimum = minimum;
        super.deposit(minimum);
    }

    public static void main(String[] args) {
        SavingAccount myAccount = new SavingAccount("김희원", 234567654, 0.34);
        myAccount.deposit(250000);
        myAccount.withdraw(50000);
        myAccount.checkBalance();
        System.out.println(myAccount.name);
        // myAccount.open / number / balance : 다른 패키지에서 접근 불가
        CheckAccount cAccount = new CheckAccount("이민정", 87542356, 500000);
        cAccount.deposit(250000);
        cAccount.withdraw(50000);
        cAccount.checkBalance();
        System.out.println(cAccount.name);
    }
}
