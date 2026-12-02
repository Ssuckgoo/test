package ch05.obj.fields;

// ============================================================
// [실습예제 5-13] static final 상수
// 포인트 : 여러 객체가 공유하는 상수는 static final로 만들어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   반지름이 2.78인 원의 면적은 24.28이고, 둘레 길이는 17.47이다.
//   반지름이 5.25인 원의 면적은 86.59이고, 둘레 길이는 32.99이다.
// ============================================================
public class Circle {
    public double radius;
    public static final double PI = 3.141592;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return radius * radius * PI;
    }

    public double getCircumference() {
        return 2 * PI * radius;
    }

    public void print() {
        System.out.printf("반지름이 %.2f인 원의 면적은 %.2f이고, 둘레 길이는 %.2f이다.%n",
                radius, getArea(), getCircumference());
    }

    public static void main(String[] args) {
        Circle c1 = new Circle(2.78);
        c1.print();
        Circle c2 = new Circle(5.25);
        c2.print();
    }
}
