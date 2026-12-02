package ch03.operator;

// ============================================================
// [실습예제 3-8] 비트 연산과 XOR 응용
// 포인트 : 같은 키로 XOR을 두 번 하면 원래 값으로 돌아와요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   -1의 이진수: 11111111111111111111111111111111
//   3
//   123
//   3
// ============================================================
public class BitComp {
    public static void main(String[] args) {
        int x = 3;
        int y = 0xffffffff;
        System.out.printf("%d의 이진수: %s%n", y, Integer.toBinaryString(y));
        System.out.println(x & y);
        int key = 120;
        System.out.println(x ^ key); // 간단한 암호화
        System.out.println((x ^ key) ^ key); // 다시 복원
    }
}
