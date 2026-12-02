package ch06.practice;

// 심화.
// 인터페이스와 instanceof
// Flyable 인터페이스(fly())를 만들고 Bird와 Airplane만 구현하게 하세요. Object 배열에 Bird, Airplane, String을 담고 날 수 있는 것만 fly()를 호출하세요.
public class Q4 {
    interface Flyable {
        void fly();
    }

    static class Bird implements Flyable {
        @Override
        public void fly() { System.out.println("새가 날아요"); }
    }

    static class Airplane implements Flyable {
        @Override
        public void fly() { System.out.println("비행기가 날아요"); }
    }

    public static void main(String[] args) {
        Object[] list = { new Bird(), "문자열", new Airplane() };
        for (Object o : list) {
            if (o instanceof Flyable) {
                ((Flyable) o).fly();
            }
        }
    }
}
