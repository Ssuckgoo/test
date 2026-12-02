package ch02.programming.basic;

// ============================================================
// [실습예제 2-3] 상수와 그 표현 방법(리터럴)
// 포인트 : 0b는 2진수, 0은 8진수, 0x는 16진수. 숫자 사이의 _는 출력되지 않아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   10
//   14
//   31
//   3.14
//   3.1415
//   1234567890123456
//   999999999
//   3.1415
// ============================================================
public class HelloLiterals {
    static long creditCardNumber = 1234_5678_9012_3456L;
    static long socialSecurityNumber = 999_99_9999L;
    static float pi = 3.14_15F;

    public static void main(String[] args) {
        System.out.println(0b1010);     // 2진수
        System.out.println(016);        // 8진수
        System.out.println(0x1F);       // 16진수
        System.out.println(3.14F);      // float
        System.out.println(3.1415D);    // double
        System.out.println(creditCardNumber);
        System.out.println(socialSecurityNumber);
        System.out.println(pi);
    }
}
