package ch08.exception;

// ============================================================
// [실습예제 8-2] 배열 범위 예외 발생
// 포인트 : 의도된 예외예요. str[1]에서 멈추고 그 뒤는 실행되지 않아요
// 참고 : 예외 메시지는 자바 버전에 따라 달라요. 슬라이드는 옛 버전 기준
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   Hello!
//   Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 1 out of bounds for length 1
//       at ch08.exception.ExceptionType2.main(ExceptionType2.java:줄번호)
// ============================================================
public class ExceptionType2 {
    public static void main(String[] args) {
        String[] str = { "Hello!" };
        System.out.println(str[0]);
        System.out.println(str[1]);
        System.out.println(str[2]);
    }
}
