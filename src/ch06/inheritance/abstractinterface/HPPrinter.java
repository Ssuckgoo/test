package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-30] 상속 + 인터페이스 구현
// 포인트 : extends와 implements를 함께 써요
// ============================================================
public class HPPrinter extends Device implements Connectable {
    @Override
    public void print() {
        System.out.println("HP 프린터입니다.");
    }

    @Override
    public void connect() {
        System.out.println(name + ", HP 프린터를 연결합니다.");
    }
}
