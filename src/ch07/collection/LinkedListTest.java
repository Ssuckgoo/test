package ch07.collection;

// ============================================================
// [실습예제 7-12] LinkedList 순회와 삽입
// 포인트 : 제네릭 없이 쓴 옛 방식이라 컴파일 경고가 나와요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   5 pascal java null c# 3.4 0.87
//   0.87 3.4 c# null java pascal 5
//   5 pascal java null c# 3.4 0.87
// ============================================================
import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListTest {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add("pascal");
        list.add("java");
        list.add("c#");
        list.add(3.4);
        list.addFirst(5);
        list.addLast(0.87);
        list.add(3, null);
        print(list.iterator());
        print(list.descendingIterator());
        for (Object o : list.toArray())
            System.out.print(o + " ");
    }

    public static void print(Iterator it) {
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();
    }
}
