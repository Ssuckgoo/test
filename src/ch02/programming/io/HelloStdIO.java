package ch02.programming.io;

// ============================================================
// [실습예제 2-8] System.in / out / err
// 포인트 : System.err는 오류 출력용 스트림이라 콘솔에서 순서가 섞일 수 있어요
// 입력 예 : 32 4.76
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   정수와 실수를 각각 입력하세요.
//   32 4.76
//   i = 32, d = 4.76
//   예외는 없습니다.
// ============================================================
public class HelloStdIO {
    public static void main(String[] args) {
        java.util.Scanner input =
                new java.util.Scanner(System.in);
        System.out.println("정수와 실수를 각각 입력하세요.");
        int i = input.nextInt();
        double d = input.nextDouble();
        System.out.println("i = " + i + ", d = " + d);
        System.err.println("예외는 없습니다.");
    }
}
