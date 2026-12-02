package ch05.practice;

// 문제.
// 객체 개수 세기
// static 필드를 사용해서 지금까지 만들어진 Counter 객체의 개수를 출력하세요.
public class Q3 {
    static class Counter {
        static int count = 0;

        Counter() {
            count++;
        }
    }

    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();
        System.out.println("만들어진 객체 수: " + Counter.count);
    }
}
