package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-32] Device 배열과 Connectable 캐스팅
// 포인트 : connect()는 Connectable 타입으로 바꿔야 호출할 수 있어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   HP 프린터입니다.
//   연결된 USB 메모리입니다.
//   연결 방법: USB, HP 프린터를 연결합니다.
//   연결 방법: USB, USB 메모리를 연결합니다.
// ============================================================
public class InterfaceTest {
    public static void main(String[] args) {
        Device[] pdev = { new HPPrinter(), new USBMemory() };
        pdev[0].print();
        pdev[1].print();
        ((Connectable) pdev[0]).connect();
        ((Connectable) pdev[1]).connect();
        // pdev[0].connect(); // Device 타입에는 connect()가 없어 불가
    }
}
