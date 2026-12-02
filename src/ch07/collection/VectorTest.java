package ch07.collection;

// ============================================================
// [실습예제 7-13] Vector 사용
// 포인트 : size는 원소 수, capacity는 내부 배열의 크기
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   size: 5
//   capacity: 10
//   [2012, 년, 6, 월, 4.35]
// ============================================================
import java.util.Vector;

public class VectorTest {
    public static void main(String[] args) {
        Vector<Object> data = new Vector<Object>();
        data.addElement(2012);
        data.add("년");
        data.addElement("6");
        data.add("월");
        data.addElement(new Double(4.35));
        System.out.println("size: " + data.size());
        System.out.println("capacity: " + data.capacity());
        System.out.println(data.toString());
    }
}
