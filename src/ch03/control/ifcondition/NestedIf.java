package ch03.control.ifcondition;

// ============================================================
// [실습예제 3-16] 중첩 if
// 포인트 : 바깥 if가 큰 분류, 안쪽 if가 세부 조건
// 입력 예 : 1 50
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   시험 종류(1 또는 2) >> 1
//   점수 >> 50
//   1종 시험 불합격
// ============================================================
import java.util.Scanner;

public class NestedIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("시험 종류(1 또는 2) >> ");
        int type = input.nextInt();
        System.out.print("점수 >> ");
        int score = input.nextInt();
        if (type == 1) {
            if (score >= 60)
                System.out.println("1종 시험 합격");
            else
                System.out.println("1종 시험 불합격");
        } else if (type == 2) {
            if (score >= 70)
                System.out.println("2종 시험 합격");
            else
                System.out.println("2종 시험 불합격");
        }
    }
}
