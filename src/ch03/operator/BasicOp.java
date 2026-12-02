package ch03.operator;

// ============================================================
// [실습예제 3-1] 대입·산술·복합 대입 연산자
// 포인트 : 정수 / 정수는 소수부를 버려요. remainder %= 7은 값을 다시 저장해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1년은 365일이며 52주입니다.
//   1
//   1
// ============================================================
public class BasicOp {
    public static void main(String[] args) {
        int day, remainder;
        day = remainder = 365;
        int week = 365 / 7;
        System.out.format("1년은 %d일이며 %d주입니다.%n", day, week);
        System.out.println(remainder %= 7);
        System.out.println(remainder);
    }
}
