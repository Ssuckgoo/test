package ch04.array.basic;

// ============================================================
// [실습예제 4-13] 래기드 배열과 이차원 배열 초기화
// 포인트 : 행마다 길이가 다를 수 있으니 반드시 [i].length를 사용해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   2 2 3
//   3 2 3 4
//   2 3
//   3 6 9
//   4 5 7 8
// ============================================================
public class MultiDimArrayInit {
    public static void main(String[] args) {
        int ragAry1[][] = new int[2][];
        ragAry1[0] = new int[2];
        ragAry1[1] = new int[3];
        ragAry1[0][0] = 4; ragAry1[0][1] = 2;
        ragAry1[1][0] = 7; ragAry1[1][1] = 3; ragAry1[1][2] = 6;
        System.out.printf("%d %d %d%n", ragAry1.length, ragAry1[0].length, ragAry1[1].length);
        int ragAry2[][] = { {2, 3}, {3, 6, 9}, {4, 5, 7, 8} };
        System.out.printf("%d %d %d %d%n", ragAry2.length, ragAry2[0].length, ragAry2[1].length,
                ragAry2[2].length);
        for (int i = 0; i < ragAry2.length; i++) {
            for (int j = 0; j < ragAry2[i].length; j++)
                System.out.print(ragAry2[i][j] + " ");
            System.out.println();
        }
    }
}
