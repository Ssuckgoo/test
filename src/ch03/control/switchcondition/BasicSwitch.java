package ch03.control.switchcondition;

// ============================================================
// [실습예제 3-17] switch로 사칙연산 선택
// 포인트 : case마다 break로 빠져나와요. default는 나머지 처리
// 입력 예 : 3.45 6.89 1
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   두 실수 입력: 3.45 6.89
//   연산(1:+, 2:-, 3:*, 4:/): 1
//   3.45 + 6.89 = 10.34
// ============================================================
import java.util.Scanner;

public class BasicSwitch {
    public static void main(String[] args) {
        double x, y;
        int op;
        Scanner input = new Scanner(System.in);
        System.out.print("두 실수 입력: ");
        x = input.nextDouble();
        y = input.nextDouble();
        System.out.print("연산(1:+, 2:-, 3:*, 4:/): ");
        op = input.nextInt();
        switch (op) {
            case 1:
                System.out.printf("%.2f + %.2f = %.2f%n", x, y, x + y); break;
            case 2:
                System.out.printf("%.2f - %.2f = %.2f%n", x, y, x - y); break;
            case 3:
                System.out.printf("%.2f * %.2f = %.2f%n", x, y, x * y); break;
            case 4:
                System.out.printf("%.2f / %.2f = %.2f%n", x, y, x / y); break;
            default:
                System.err.println("연산자 번호를 잘못 입력했습니다.");
        }
    }
}
