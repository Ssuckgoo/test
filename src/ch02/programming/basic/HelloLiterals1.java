package ch02.programming.basic;

// ============================================================
// [실습예제 2-4] 문자와 특수 문자
// 포인트 : char는 작은따옴표로 감싼 한 글자. '\n'을 출력하면 빈 줄이 생겨요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   a
//   b
//   가
//   각
//   1
//
//
//   가
// ============================================================
public class HelloLiterals1 {
    public static void main(String[] args) {
        System.out.println('a');          // 일반 문자
        System.out.println('b');          // 일반 문자
        System.out.println('가');         // 한글 문자
        System.out.println('각');         // 한글 문자
        System.out.println('1');          // 숫자 모양 문자
        System.out.println('\n');        // 줄바꿈 문자
        System.out.println('\uAC00');    // Unicode: 가
    }
}
