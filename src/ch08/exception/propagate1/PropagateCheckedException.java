package ch08.exception.propagate1;

// ============================================================
// [실습예제 8-7] main()에서 throws 선언
// 포인트 : 예외 처리를 호출한 쪽(JVM)으로 떠넘겨요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   class java.lang.Object
// ============================================================
public class PropagateCheckedException {
    public static void main(String[] args) throws ClassNotFoundException {
        System.out.println(Class.forName("java.lang.Object"));
    }
}
