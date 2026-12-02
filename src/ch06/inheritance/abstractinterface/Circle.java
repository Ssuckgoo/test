package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-25] draw()를 구현한 Circle
// 포인트 : 추상 메소드를 구현해야 구체 클래스가 돼요
// ============================================================
public class Circle extends Shape {
    double radius;

    public Circle(double x, double y, double radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public void draw() {
        super.drawCenter();
        System.out.printf("반지름: %.2f%n", radius);
        System.out.printf("원 면적: %.2f%n", radius * radius * Math.PI);
    }
}
