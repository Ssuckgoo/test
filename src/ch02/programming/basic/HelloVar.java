package ch02.programming.basic;

// ============================================================
// [실습예제 2-5] 변수 선언과 초기화
// 포인트 : int 범위를 넘는 정수는 L을 붙여요. 1500E8은 1500 x 10의 8승
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   10
//   32767
//   150000000000
//   1.5E11
//   10
//   20
// ============================================================
public class HelloVar {
    public static void main(String[] args) {
        byte b = 0xA;
        short s = 32767;
        long distance = 1500_00_000000L;
        double d = 1500E8D;
        int x, y = 10, z = 20;
        System.out.println(b);
        System.out.println(s);
        System.out.println(distance);
        System.out.println(d);
        System.out.println(y);
        System.out.println(z);
    }
}
