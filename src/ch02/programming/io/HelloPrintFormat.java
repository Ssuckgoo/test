package ch02.programming.io;

// ============================================================
// [실습예제 2-10] printf()와 format()
// 포인트 : 숫자는 폭, -는 왼쪽 정렬, 0은 빈 칸 채우기, .2는 소수 자릿수
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   123456 123456 123456
//       10     12      a
//   20     24     14
//      +30 000036 00001E
//      128    200     80
//     3.14  3.142 3.1416
// ============================================================
public class HelloPrintFormat {
    public static void main(String[] args) {
        System.out.println("123456 123456 123456");
        System.out.format("%6d %6o %6x %n", 10, 10, 10);
        System.out.format("%-6d %-6o %-6x %n", 20, 20, 20);
        System.out.printf("%+6d %06o %06X %n", 30, 30, 30);
        System.out.printf("%6d %6d %6d %n", 128, 200, 80);
        System.out.printf("%6.2f %6.3f %6.4f %n",
                3.141592, 3.141592, 3.141592);
    }
}
