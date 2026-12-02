package ch03.operator;

// ============================================================
// [실습예제 3-12] 산술 연산의 주의점
// 포인트 : 마지막 줄에서 ArithmeticException이 나는 것이 정상이에요(의도된 예외)
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   32767 32767
//   NaN
//   Infinity
//   Exception in thread "main" java.lang.ArithmeticException: / by zero
//       at ch03.operator.DivideByZero.main(DivideByZero.java:줄번호)
// ============================================================
public class DivideByZero {
    public static void main(String[] args) {
        short data1 = 32766;
        short data2 = 1;
        short data3 = (short) (data1 + data2);
        short data4 = 32767;
        System.out.println(data3 + " " + data4);
        System.out.println(0.0 / 0.0);
        System.out.println(3.0 / 0.0);
        System.out.println(3 / 0);
    }
}
