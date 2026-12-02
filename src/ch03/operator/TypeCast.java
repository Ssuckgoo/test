package ch03.operator;

// ============================================================
// [실습예제 3-10] 자동 형변환과 명시적 형변환
// 포인트 : 큰 범위에서 작은 범위로는 캐스트 필요. 상위 비트가 버려질 수 있어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   -129의 이진수: 11111111111111111111111101111111
//   127의 이진수: 1111111
//   1
//   0
//   0.75
//   11.0
// ============================================================
public class TypeCast {
    public static void main(String[] args) {
        byte bt = (byte) -129;
        System.out.printf("-129의 이진수: %s%n", Integer.toBinaryString(-129));
        System.out.printf("%d의 이진수: %s%n", bt, Integer.toBinaryString(bt));
        int n = (int) (5.0 / 4.0);
        System.out.println(n);
        System.out.println(3 / 4);
        System.out.println(3 / 4.0);
        double d = 3 + 4 * 2;
        System.out.println(d);
    }
}
