package ch03.operator;

// ============================================================
// [실습예제 3-7] 비트 이동 연산자
// 포인트 : >>는 부호 유지, >>>는 왼쪽을 0으로 채워요. 음수에서 차이가 커요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   -24(11111111111111111111111111101000) >> 3 = -3(11111111111111111111111111111101)
//   -24(11111111111111111111111111101000) << 3 = -192(11111111111111111111111101000000)
//   -24(11111111111111111111111111101000) >>> 3 = 536870909(11111111111111111111111111101)
// ============================================================
public class BitShiftOP {
    public static void main(String[] args) {
        int x = -24, n = 3;
        System.out.printf("%d(%s) >> %d = %d(%s)%n",
                x, Integer.toBinaryString(x), n, x >> n,
                Integer.toBinaryString(x >> n));
        System.out.printf("%d(%s) << %d = %d(%s)%n",
                x, Integer.toBinaryString(x), n, x << n,
                Integer.toBinaryString(x << n));
        System.out.printf("%d(%s) >>> %d = %d(%s)%n",
                x, Integer.toBinaryString(x), n, x >>> n,
                Integer.toBinaryString(x >>> n));
    }
}
