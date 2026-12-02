package ch04.control.loop;

// ============================================================
// [실습예제 4-6] 3의 배수만 건너뛰는 continue
// 포인트 : 이번 회차만 건너뛰고 반복은 계속돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1 2 4 5 7 8 10
// ============================================================
public class Continue {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
