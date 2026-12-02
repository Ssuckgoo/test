package ch04.array.app;

// ============================================================
// [실습예제 4-15] 입력한 크기로 배열 생성
// 포인트 : 배열 크기는 실행 중에 정할 수 있지만 생성 뒤에는 고정이에요
// 입력 예 : 4 34 67 87 89
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   배열 크기 입력 >> 4
//   성적 입력 >> 34 67 87 89
//   34 67 87 89
// ============================================================
import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("배열 크기 입력 >> ");
        int size = input.nextInt();
        int score[] = new int[size];
        System.out.print("성적 입력 >> ");
        for (int i = 0; i < score.length; i++)
            score[i] = input.nextInt();
        for (int value : score)
            System.out.print(value + " ");
    }
}
