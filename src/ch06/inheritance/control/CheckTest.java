package ch06.inheritance.control;

// ============================================================
// [실습예제 6-10] 다른 패키지의 비하위 클래스
// 포인트 : Account의 멤버 중 public만 접근할 수 있어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   김희원 계좌번호 234567654, 잔액 200000
//   김희원
//   이민정 계좌번호 87542356, 잔액 700000
//   이민정
//   500000
// ============================================================
import ch06.inheritance.access.SavingAccount;

public class CheckTest {
    public static void main(String[] args) {
        SavingAccount myAccount = new SavingAccount("김희원", 234567654, 0.34);
        myAccount.deposit(250000);
        myAccount.withdraw(50000);
        myAccount.checkBalance();
        System.out.println(myAccount.name);
        // open / number / balance는 접근 불가
        CheckAccount cAccount = new CheckAccount("이민정", 87542356, 500000);
        cAccount.deposit(250000);
        cAccount.withdraw(50000);
        cAccount.checkBalance();
        System.out.println(cAccount.name);
        System.out.println(cAccount.minimum); // 같은 패키지의 default
    }
}
