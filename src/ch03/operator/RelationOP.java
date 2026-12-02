package ch03.operator;

// ============================================================
// [실습예제 3-4] 관계 연산자
// 포인트 : 관계 연산의 결과는 항상 boolean. ==는 비교, =는 대입
// 입력 예 : 30 40
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   두 수를 입력 >> 30 40
//   30 >  40 -> false
//   30 >= 40 -> false
//   30 <  40 -> true
//   30 <= 40 -> true
//   30 == 40 -> false
//   30 != 40 -> true
// ============================================================
import java.util.Scanner;

public class RelationOP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("두 수를 입력 >> ");
        int x = input.nextInt();
        int y = input.nextInt();
        System.out.printf("%d >  %d -> %b%n", x, y, x > y);
        System.out.printf("%d >= %d -> %b%n", x, y, x >= y);
        System.out.printf("%d <  %d -> %b%n", x, y, x < y);
        System.out.printf("%d <= %d -> %b%n", x, y, x <= y);
        System.out.printf("%d == %d -> %b%n", x, y, x == y);
        System.out.printf("%d != %d -> %b%n", x, y, x != y);
    }
}
