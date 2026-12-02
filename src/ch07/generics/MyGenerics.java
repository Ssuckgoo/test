package ch07.generics;

// ============================================================
// [실습예제 7-17] 제네릭 메소드
// 포인트 : 메소드 앞의 <T>가 타입 매개변수 선언이에요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   5
//   type casting
//   output
// ============================================================
public class MyGenerics {
    public static <T> T get(T[] ary, int index) {
        return ary[index];
    }

    public static <T> T getLast(T[] ary) {
        return ary[ary.length - 1];
    }

    public static void main(String[] args) {
        Integer[] n = {3, 4, 5, 7};
        System.out.println(MyGenerics.get(n, 2));
        String[] s = {"Generics", "type casting", "input", "output"};
        System.out.println(MyGenerics.get(s, 1));
        System.out.println(MyGenerics.getLast(s));
    }
}
