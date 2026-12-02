package ch03.operator;

// ============================================================
// [실습예제 3-2] 증가와 감소 연산자
// 포인트 : ++n은 먼저 증가, n++은 먼저 사용하고 나중에 증가
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   50 30
//   50 31
//   51 31
//   50 31
//   50 30
// ============================================================
public class IncDecOp {
    public static void main(String[] args) {
        int n = 50, m = 30;
        System.out.printf("%d %d%n", n, m);
        System.out.printf("%d %d%n", n++, ++m);
        System.out.printf("%d %d%n", n, m);
        System.out.printf("%d %d%n", --n, m--);
        System.out.printf("%d %d%n", n, m);
    }
}
