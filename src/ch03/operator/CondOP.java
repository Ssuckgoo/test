package ch03.operator;

// ============================================================
// [실습예제 3-3] 조건 연산자 ? :
// 포인트 : 조건식 ? 참일 때 값 : 거짓일 때 값
// 참고 : 슬라이드 결과에는 "31은"으로 적혀 있지만, 코드대로면 "31는"이 출력돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   31는 홀수다.
//   3.450000와 6.790000 중에서 6.790000가 더 크다.
// ============================================================
public class CondOP {
    public static void main(String[] args) {
        int point = 31;
        String str = (point % 2 == 0) ? "짝수" : "홀수";
        System.out.printf("%d는 %s다.%n", point, str);
        double x = 3.45, y = 6.79;
        double max = (x > y) ? x : y;
        System.out.printf("%.6f와 %.6f 중에서 %.6f가 더 크다.%n", x, y, max);
    }
}
