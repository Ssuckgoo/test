package ch06.inheritance.overloading;

// ============================================================
// [실습예제 6-22] add() 메소드 오버로딩
// 포인트 : 이름은 같고 매개변수의 개수·타입·순서가 달라요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   9
//   18
//   30
// ============================================================
public class Sum {
    private int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public int add(int[] a, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Sum adder = new Sum();
        System.out.println(adder.add(3, 6));
        System.out.println(adder.add(3, 6, 9));
        System.out.println(adder.add(new int[] {3, 6, 9, 12}, 4));
    }
}
