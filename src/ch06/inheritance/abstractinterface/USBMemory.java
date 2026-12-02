package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-31] 상속 + 인터페이스 구현
// 포인트 : 같은 약속을 다른 내용으로 구현해요
// ============================================================
public class USBMemory extends Device implements Connectable {
    @Override
    public void print() {
        System.out.println("연결된 USB 메모리입니다.");
    }

    @Override
    public void connect() {
        System.out.println(name + ", USB 메모리를 연결합니다.");
    }
}
