package ch04.control.loop;

// ============================================================
// [실습예제 4-1] 1에서 10까지 출력하는 while
// 포인트 : 조건을 먼저 검사해요. 반복이 끝난 뒤 i는 11
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1 2 3 4 5 6 7 8 9 10
// ============================================================
public class While {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 10)
            System.out.print(i++ + " ");
        System.out.println();
    }
}
