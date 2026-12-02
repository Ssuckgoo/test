package ch02.programming.io;

// ============================================================
// [실습예제 2-11] import 문장 사용
// 포인트 : import 하면 java.util.Scanner 대신 Scanner만 써도 돼요
// 입력 예 : 20 1011
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   두 수를 입력하세요.
//   20 1011
//   num1 = 20, num2 = 1011
// ============================================================
import java.util.Scanner;

public class HelloOutput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("두 수를 입력하세요.");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        System.out.printf("num1 = %d, num2 = %d",
                num1, num2);
    }
}
