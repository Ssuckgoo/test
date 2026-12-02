package ch04.array.basic;

// ============================================================
// [실습예제 4-10] 선언 이후 초기화와 재대입
// 포인트 : 선언 뒤에는 new int[] {...} 형태로 써야 해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   2 4 7
//   23 46 78
// ============================================================
public class ArrayInit2 {
    public static void main(String[] args) {
        int score[];
        score = new int[] { 2, 4, 7 };
        System.out.printf("%d %d %d%n", score[0], score[1], score[2]);
        score = new int[] { 23, 46, 78 };
        System.out.printf("%d %d %d%n", score[0], score[1], score[2]);
    }
}
