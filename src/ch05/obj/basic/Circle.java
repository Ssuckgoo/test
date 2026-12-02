package ch05.obj.basic;

// ============================================================
// [실습예제 5-11] 정적 필드 PI
// 포인트 : static은 모든 객체가 공유. Circle.PI처럼 클래스 이름으로 접근해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   원주율: 3.141592
//   반지름 2.78인 원의 면적은 24.28이다.
//   반지름 5.25인 원의 면적은 86.59이다.
//   변경된 원주율: 3.14159265
// ============================================================
public class Circle {
    public double radius;
    public static double PI = 3.141592;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return radius * radius * PI;
    }

    public void print() {
        System.out.printf("반지름 %.2f인 원의 면적은 %.2f이다.%n", radius, getArea());
    }

    public static void main(String[] args) {
        System.out.println("원주율: " + Circle.PI);
        Circle c1 = new Circle(2.78);
        c1.print();
        Circle c2 = new Circle(5.25);
        c2.print();
        c2.PI = 3.14159265;
        System.out.println("변경된 원주율: " + c2.PI);
    }
}
