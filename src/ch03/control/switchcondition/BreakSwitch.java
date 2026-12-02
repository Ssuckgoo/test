package ch03.control.switchcondition;

// ============================================================
// [실습예제 3-18] case를 묶어 분기 계산
// 포인트 : break가 없으면 다음 case로 계속 흘러가는 성질을 이용해요
// 입력 예 : 5
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   선택 월(month)을 입력: 5
//   5월은 2분기입니다.
// ============================================================
import java.util.Scanner;

public class BreakSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("선택 월(month)을 입력: ");
        int month = input.nextInt();
        switch (month) {
            case 1: case 2: case 3:
                System.out.printf("%d월은 1분기입니다.%n", month); break;
            case 4: case 5: case 6:
                System.out.printf("%d월은 2분기입니다.%n", month); break;
            case 7: case 8: case 9:
                System.out.printf("%d월은 3분기입니다.%n", month); break;
            case 10: case 11: case 12:
                System.out.printf("%d월은 4분기입니다.%n", month); break;
            default:
                System.err.println("월(month)을 잘못 입력하셨습니다.");
        }
    }
}
