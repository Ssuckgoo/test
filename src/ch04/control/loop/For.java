package ch04.control.loop;

// ============================================================
// [실습예제 4-3] 여러 형태의 for
// 포인트 : 본문이 없는 for는 끝에 ;을 붙여요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1 2 3 4 5 6 7 8 9 10
//   합: 55
//   1에서 1까지 합은 1입니다.
//   1에서 2까지 합은 3입니다.
//   1에서 3까지 합은 6입니다.
//   1에서 4까지 합은 10입니다.
//   1에서 5까지 합은 15입니다.
// ============================================================
public class For {
    public static void main(String[] args) {
        int i = 1;
        for (; i <= 10; i++)
            System.out.print(i + " ");
        System.out.println();
        int sum = 0;
        for (i = 1, sum = 0; i <= 10; sum += i++);
        System.out.printf("합: %d%n", sum);
        for (int j = 1, total = 0; j <= 5; j++) {
            total += j;
            System.out.printf("1에서 %d까지 합은 %d입니다.%n", j, total);
        }
    }
}
