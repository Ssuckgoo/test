package ch07.collection;

// ============================================================
// [실습예제 7-14] HashSet 집합 연산
// 포인트 : 중복은 저장되지 않아요. removeAll()은 차집합
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   3 5 7 8 9
//   2 3 5
//   A - B = [7, 8, 9]
// ============================================================
import java.util.HashSet;
import java.util.Iterator;

public class HashSetTest {
    public static void main(String[] args) {
        HashSet<Integer> setA = new HashSet<Integer>();
        HashSet<Integer> setB = new HashSet<Integer>();
        setA.add(3); setA.add(5); setA.add(7);
        setA.add(8); setA.add(9); setA.add(7); // 중복
        setB.add(5); setB.add(3); setB.add(2);
        printHashSet(setA);
        printHashSet(setB);
        boolean isChanged = setA.removeAll(setB);
        System.out.print("A - B = ");
        if (isChanged) System.out.println(setA);
    }

    public static void printHashSet(HashSet<Integer> s) {
        Iterator<Integer> i = s.iterator();
        while (i.hasNext()) System.out.print(i.next() + " ");
        System.out.println();
    }
}
