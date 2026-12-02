package ch08.exception;

// ============================================================
// [실습예제 8-1] NullPointerException 발생
// 포인트 : 의도된 예외예요. null 참조에 점(.)을 찍으면 발생해요
// 참고 : 자세한 예외 메시지(Cannot invoke ...)는 최신 자바에서 나와요. 슬라이드는 옛 버전 기준
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "ch08.exception.ExceptionType1.str" is null
//       at ch08.exception.ExceptionType1.main(ExceptionType1.java:줄번호)
// ============================================================
public class ExceptionType1 {
    static String str;

    public static void main(String[] args) {
        System.out.println(str.length());
    }
}
