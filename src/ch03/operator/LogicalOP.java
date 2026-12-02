package ch03.operator;

// ============================================================
// [실습예제 3-5] 논리 연산자
// 포인트 : AND는 둘 다 true, OR는 하나라도 true면 true. 단락 평가에 주의
//
// 실행 결과 (JDK 21에서 실제로 실행)
//    true &&  true |  true
//    true && false | false
//   false &&  true | false
//    true || false |  true
//   false || false | false
//   ! true          | false
//   !false          |  true
// ============================================================
public class LogicalOP {
    public static void main(String[] args) {
        System.out.printf("%5b && %5b | %5b%n", true, true, true && true);
        System.out.printf("%5b && %5b | %5b%n", true, false, true && false);
        System.out.printf("%5b && %5b | %5b%n", false, true, false && true);
        System.out.printf("%5b || %5b | %5b%n", true, false, true || false);
        System.out.printf("%5b || %5b | %5b%n", false, false, false || false);
        System.out.printf("!%5b          | %5b%n", true, !true);
        System.out.printf("!%5b          | %5b%n", false, !false);
    }
}
