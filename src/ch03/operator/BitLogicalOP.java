package ch03.operator;

// ============================================================
// [실습예제 3-6] 비트 논리 연산자
// 포인트 : 정수를 2진수 비트열로 연산해요. ~x는 -x-1과 같아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   4 & 7 = 4
//   4 | 7 = 7
//   4 ^ 7 = 3
//   ~4 = -5
//   4 : 100
//   7 : 111
//   ~4: 11111111111111111111111111111011
// ============================================================
public class BitLogicalOP {
    public static void main(String[] args) {
        int x = 4, y = 7;
        System.out.printf("%d & %d = %d%n", x, y, x & y);
        System.out.printf("%d | %d = %d%n", x, y, x | y);
        System.out.printf("%d ^ %d = %d%n", x, y, x ^ y);
        System.out.printf("~%d = %d%n", x, ~x);
        System.out.printf("%d : %s%n", x, Integer.toBinaryString(x));
        System.out.printf("%d : %s%n", y, Integer.toBinaryString(y));
        System.out.printf("~%d: %s%n", x, Integer.toBinaryString(~x));
    }
}
