package ch03.control.ifcondition;

// ============================================================
// [실습예제 3-15] 연속 조건 if-else if
// 포인트 : 위에서부터 검사하고 처음 true인 블록만 실행. 큰 값부터 배치해요
// 입력 예 : 88
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   성적을 입력: 88
//   학점: B
// ============================================================
import java.util.Scanner;

public class GradeIfelse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("성적을 입력: ");
        int points = input.nextInt();
        char grade;
        if (90 <= points)
            grade = 'A';
        else if (80 <= points)
            grade = 'B';
        else if (70 <= points)
            grade = 'C';
        else
            grade = 'F';
        System.out.println("학점: " + grade);
    }
}
