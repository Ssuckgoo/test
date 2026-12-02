package ch03.operator;

// ============================================================
// [실습예제 3-9] 비트 마스크로 특정 비트 읽기
// 포인트 : 1 << (n-1)로 n번째 비트만 1인 마스크를 만들어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1의 이진수: 1
//   -1의 이진수: 11111111111111111111111111111111
//   2879569의 이진수: 1010111111000001010001
//   오른쪽에서 4번째 비트: 0
// ============================================================
public class BitMask {
    public static void main(String[] args) {
        int plus = 1, minus = -1;
        System.out.printf("%d의 이진수: %s%n", plus, Integer.toBinaryString(plus));
        System.out.printf("%d의 이진수: %s%n", minus, Integer.toBinaryString(minus));
        int x = 2879569;
        int num = 4;
        int mask = 1 << (num - 1);
        System.out.printf("%d의 이진수: %s%n", x, Integer.toBinaryString(x));
        System.out.printf("오른쪽에서 %d번째 비트: %d%n", num, (x & mask) == 0 ? 0 : 1);
    }
}
