package ch04.array.basic;

// ============================================================
// [실습예제 4-14] 문자열 배열과 중첩 for-each
// 포인트 : 바깥에서 한 행(String[])을 받고 안쪽에서 원소를 꺼내요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   C++ Java C#
//   홍 길동
//   최 영 희
//   Tiger Woods
// ============================================================
public class UsingArray {
    public static void main(String[] args) {
        String name[] = { "C++", "Java", "C#" };
        for (String str : name)
            System.out.print(str + " ");
        System.out.println();
        String data[][] = {
            { "홍", "길동" },
                    { "최", "영", "희" },
                    { "Tiger", "Woods" }
        };
        for (String ary[] : data) {
            for (String value : ary)
                System.out.print(value + " ");
            System.out.println();
        }
    }
}
