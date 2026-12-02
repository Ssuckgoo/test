package ch05.practice;

// 심화.
// 생성자 오버로딩과 this()
// Rectangle 클래스에 생성자 3개(인자 없음 = 1x1, 한 변 = 정사각형, 가로·세로)를 this()를 활용해 만들고 넓이를 출력하세요.
public class Q4 {
    static class Rectangle {
        int w, h;

        Rectangle() { this(1); }

        Rectangle(int side) { this(side, side); }

        Rectangle(int w, int h) {
            this.w = w;
            this.h = h;
        }

        int area() { return w * h; }
    }

    public static void main(String[] args) {
        System.out.println(new Rectangle().area());
        System.out.println(new Rectangle(5).area());
        System.out.println(new Rectangle(3, 4).area());
    }
}
