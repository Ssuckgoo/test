package ch04.array.basic;

// ============================================================
// [실습예제 4-9] 배열 초기화
// 포인트 : 초기값 개수가 곧 배열의 길이가 돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   국어: 2.78
//   영어: 4.28
//   수학: 3.18
// ============================================================
public class ArrayInit {
    public static void main(String[] args) {
        double dScore[] = { 2.78, 4.28, 3.18 };
        String subject[] = { "국어", "영어", "수학" };
        System.out.println(subject[0] + ": " + dScore[0]);
        System.out.println(subject[1] + ": " + dScore[1]);
        System.out.println(subject[2] + ": " + dScore[2]);
    }
}
