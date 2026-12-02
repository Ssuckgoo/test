package ch04.control.loop;

// ============================================================
// [실습예제 4-2] 1에서 10까지 출력하는 do while
// 포인트 : 본문이 최소 1번은 실행돼요. while(...) 뒤에 ; 필수
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1 2 3 4 5 6 7 8 9 10
// ============================================================
public class Dowhile {
    public static void main(String[] args) {
        int i = 1;
        do {
            System.out.print(i++ + " ");
        } while (i <= 10);
        System.out.println();
    }
}
