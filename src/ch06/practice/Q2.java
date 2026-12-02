package ch06.practice;

// 문제.
// 생성자 호출 순서
// A를 상속한 B, B를 상속한 C를 만들고 각 생성자에서 자기 이름을 출력하게 하세요. new C()를 실행하면 어떤 순서로 출력되는지 먼저 예상해 보세요.
public class Q2 {
    static class A {
        A() { System.out.println("A 생성자"); }
    }

    static class B extends A {
        B() { System.out.println("B 생성자"); }
    }

    static class C extends B {
        C() { System.out.println("C 생성자"); }
    }

    public static void main(String[] args) {
        new C();    // 상위 -> 하위 순서로 실행돼요
    }
}
