package ch04.control.loop;

// ============================================================
// [실습예제 4-5] 7에서 반복을 종료하는 break
// 포인트 : break를 만나면 증감식도 실행하지 않고 빠져나가요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1 2 3 4 5 6 7
// ============================================================
public class Break {
    public static void main(String[] args) {
        int i = 1;
        for (i = 1; i < 10; i++) {
            System.out.print(i + " ");
            if (i == 7) break;
        }
        System.out.println();
    }
}
