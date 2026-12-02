package ch07.javalang;

// ============================================================
// [실습예제 7-3] 박싱과 언박싱
// 포인트 : 기본형과 래퍼 객체 사이의 변환은 자동으로 일어나요
// 참고 : 출력 문구가 "원주율"이지만 계산식은 반지름 x PI 예요(원주는 2 x 반지름 x PI)
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   지름: 5.98
//   원주율: 9.393362034233482
//   5 + 5 = 10
//   true
// ============================================================
public class BoxingUnboxing {
    public static void main(String[] args) {
        Double radius = new Double(2.99); // boxing
        double r = radius.doubleValue(); // unboxing
        System.out.println("지름: " + radius * 2);
        System.out.println("원주율: " + radius * Math.PI);
        Integer x = 5; // boxing
        System.out.printf("%d + %d = %d%n", x, x, x + x); // unboxing
        Boolean b = true; // boxing
        System.out.println((boolean) b); // unboxing
    }
}
