package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-26] draw()를 구현한 Rectangle
// 포인트 : 같은 draw()를 다른 방식으로 구현해요
// ============================================================
public class Rectangle extends Shape {
    double width, height;

    public Rectangle(double x, double y, double width, double height) {
        super(x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        super.drawCenter();
        System.out.printf("가로: %.2f, 세로: %.2f%n", width, height);
        System.out.printf("사각형 면적: %.2f%n", width * height);
    }
}
