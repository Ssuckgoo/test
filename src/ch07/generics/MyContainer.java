package ch07.generics;

// ============================================================
// [실습예제 7-16] 제네릭 클래스
// 포인트 : 다른 타입을 넣으려 하면 컴파일 단계에서 막아줘요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   algo
//   C#
//   java
// ============================================================
import java.util.ArrayList;

public class MyContainer<E> {
    private ArrayList<E> list;

    public MyContainer() {
        list = new ArrayList<E>();
    }

    public E get(int index) {
        return list.get(index);
    }

    public void add(E element) {
        list.add(element);
    }

    public static void main(String[] args) {
        MyContainer<String> p1 = new MyContainer<String>();
        p1.add("algo");
        p1.add("C#");
        // p1.add(5); // 타입 불일치: 컴파일 오류
        p1.add("java");
        System.out.println(p1.get(0));
        System.out.println(p1.get(1));
        System.out.println(p1.get(2));
    }
}
