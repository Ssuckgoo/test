package ch07.practice;

// 심화.
// 제네릭 Pair
// 서로 다른 두 타입의 값을 저장하는 제네릭 클래스 Pair<A, B>를 만들고 ("홍길동", 20)을 저장해 출력하세요.
public class Q4 {
    static class Pair<A, B> {
        private A first;
        private B second;

        Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        A getFirst() { return first; }

        B getSecond() { return second; }
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<String, Integer>("홍길동", 20);
        System.out.println(p.getFirst() + " / " + p.getSecond());
    }
}
