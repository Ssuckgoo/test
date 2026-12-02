package ch06.inheritance.overloading;

// ============================================================
// [실습예제 6-23] 정적/비정적 메소드 오버로딩
// 포인트 : static 여부가 아니라 매개변수가 기준이에요
// 참고 : 슬라이드에는 32.83이지만 실제로는 32.830000000000005. 실수 오차를 설명하기 좋아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   32.830000000000005
//   22.78
// ============================================================
public class MyMath {
    double x, y;

    public MyMath(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double multiply() {
        return x * y;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static void main(String[] args) {
        MyMath math = new MyMath(4.9, 6.7);
        System.out.println(math.multiply());
        System.out.println(MyMath.multiply(3.4, 6.7));
    }
}
