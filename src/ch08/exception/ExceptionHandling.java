package ch08.exception;

// ============================================================
// [실습예제 8-3] try-catch-finally
// 포인트 : 예외가 난 뒤의 try 문장은 건너뛰지만 finally는 실행돼요
// 참고 : 예외 메시지는 자바 버전에 따라 달라요. 슬라이드는 옛 버전 기준
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   e: java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 2
//   finally 실행
//   프로그램이 정상적으로 종료됩니다.
// ============================================================
public class ExceptionHandling {
    static int num;

    public static void main(String[] args) {
        String[] str = { "안녕하세요!", "Hello!" };
        try {
            System.out.println(str[3]);
            System.out.println(num / 0);
        } catch (Exception e) {
            System.out.println("e: " + e);
        } finally {
            System.out.println("finally 실행");
        }
        System.out.println("프로그램이 정상적으로 종료됩니다.");
    }
}
