package ch04.array.basic;

// ============================================================
// [실습예제 4-8] 배열 원소 접근과 범위 오류
// 포인트 : points[3]에서 예외가 나는 것이 정상이에요(의도된 예외)
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   3
//   28.0
//   29.0
//   30.0
//   Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
//       at ch04.array.basic.ArrayBasic.main(ArrayBasic.java:줄번호)
// ============================================================
public class ArrayBasic {
    public static void main(String[] args) {
        double[] points = new double[3];
        points[0] = 28;
        points[1] = 29;
        points[2] = 30;
        System.out.println(points.length);
        System.out.println(points[0]);
        System.out.println(points[1]);
        System.out.println(points[2]);
        System.out.println(points[3]); // 범위 밖 접근
    }
}
