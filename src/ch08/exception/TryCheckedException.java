package ch08.exception;

// ============================================================
// [실습예제 8-6] try-catch로 체크 예외 처리
// 포인트 : 클래스가 존재하므로 catch는 실행되지 않아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   class java.lang.Object
// ============================================================
public class TryCheckedException {
    public static void main(String[] args) {
        try {
            System.out.println(Class.forName("java.lang.Object"));
        } catch (ClassNotFoundException ex) {
            System.out.println(ex);
        }
    }
}
