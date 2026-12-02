package ch06.inheritance.abstractinterface;

// ============================================================
// [실습예제 6-24] 추상 클래스 Shape
// 포인트 : 추상 클래스는 new로 만들 수 없어요
// ============================================================
public abstract class Shape {
    protected double x, y;

    public Shape(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void drawCenter() {
        System.out.println("(x, y) = " + x + ", " + y);
    }
    public abstract void draw();

    public static void main(String[] args) {
        // Shape s = new Shape(3.1, 4.5); // 추상 클래스: 생성 불가
    }
}
